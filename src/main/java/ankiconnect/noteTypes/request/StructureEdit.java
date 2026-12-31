package ankiconnect.noteTypes.request;

import ankiconnect.noteTypes.response.NoteTypeField;
import ankiconnect.noteTypes.response.NoteTypeTemplate;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * One structural edit applied by {@code noteTypes.editStructure}. The {@code op} discriminator
 * selects which payload properties are used, and each operation carries only its own:
 *
 * <ul>
 *   <li>{@code addField}: {@code field}, plus an optional insertion {@code index}</li>
 *   <li>{@code updateField}: the {@code name} of the field and its {@code patch}</li>
 *   <li>{@code moveField}: the {@code name} of the field and the target {@code index}</li>
 *   <li>{@code removeField}: the {@code name} of the field</li>
 *   <li>{@code addTemplate}: {@code template}, plus an optional insertion {@code index}</li>
 *   <li>{@code updateTemplate}: the {@code name} of the template and its {@code patch}</li>
 *   <li>{@code moveTemplate}: the {@code name} of the template and the target {@code index}</li>
 *   <li>{@code removeTemplate}: the {@code name} of the template</li>
 * </ul>
 *
 * <p>Prefer the static factory for the operation you need; it selects the right payload and
 * validates the combination.</p>
 *
 * @param op which structural edit to apply
 * @param field the field to add, for {@code addField}; {@code null} otherwise
 * @param index the insertion or target position, for {@code addField}, {@code addTemplate},
 *              {@code moveField}, or {@code moveTemplate}; {@code null} otherwise
 * @param name the name of the field or template being updated, moved, or removed; {@code null}
 *             for {@code addField} and {@code addTemplate}
 * @param template the template to add, for {@code addTemplate}; {@code null} otherwise
 * @param patch the properties to change, for {@code updateField} or {@code updateTemplate};
 *              {@code null} otherwise
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record StructureEdit(StructureEditOp op,
                            NoteTypeField field,
                            Integer index,
                            String name,
                            NoteTypeTemplate template,
                            Patch patch) {

    public StructureEdit {
        Objects.requireNonNull(op, "op must not be null");
        switch (op) {
            case ADD_FIELD -> {
                Objects.requireNonNull(field, "field must not be null for addField");
                if (name != null || template != null || patch != null) {
                    throw new IllegalStateException("addField accepts only field and index");
                }
            }
            case ADD_TEMPLATE -> {
                Objects.requireNonNull(template, "template must not be null for addTemplate");
                if (name != null || field != null || patch != null) {
                    throw new IllegalStateException("addTemplate accepts only template and index");
                }
            }
            case UPDATE_FIELD, UPDATE_TEMPLATE -> {
                if (name == null || name.isEmpty()) {
                    throw new IllegalStateException("name must not be empty for " + op);
                }
                Objects.requireNonNull(patch, "patch must not be null for " + op);
                if (field != null || template != null) {
                    throw new IllegalStateException(op + " accepts only name and patch");
                }
            }
            case MOVE_FIELD, MOVE_TEMPLATE -> {
                if (name == null || name.isEmpty()) {
                    throw new IllegalStateException("name must not be empty for " + op);
                }
                Objects.requireNonNull(index, "index must not be null for " + op);
                if (field != null || template != null || patch != null) {
                    throw new IllegalStateException(op + " accepts only name and index");
                }
            }
            case REMOVE_FIELD, REMOVE_TEMPLATE -> {
                if (name == null || name.isEmpty()) {
                    throw new IllegalStateException("name must not be empty for " + op);
                }
                if (index != null || field != null || template != null || patch != null) {
                    throw new IllegalStateException(op + " accepts only name");
                }
            }
        }
    }

    /**
     * Adds a field, appended when no index is given.
     */
    public static StructureEdit addField(NoteTypeField field, Integer index) {
        return new StructureEdit(StructureEditOp.ADD_FIELD, field, index, null, null, null);
    }

    public static StructureEdit addField(NoteTypeField field) {
        return addField(field, null);
    }

    /**
     * Adds a template, appended when no index is given.
     */
    public static StructureEdit addTemplate(NoteTypeTemplate template, Integer index) {
        return new StructureEdit(StructureEditOp.ADD_TEMPLATE, null, index, null, template, null);
    }

    public static StructureEdit addTemplate(NoteTypeTemplate template) {
        return addTemplate(template, null);
    }

    public static StructureEdit updateField(String name, Patch patch) {
        return new StructureEdit(StructureEditOp.UPDATE_FIELD, null, null, name, null, patch);
    }

    public static StructureEdit updateTemplate(String name, Patch patch) {
        return new StructureEdit(StructureEditOp.UPDATE_TEMPLATE, null, null, name, null, patch);
    }

    public static StructureEdit moveField(String name, int index) {
        return new StructureEdit(StructureEditOp.MOVE_FIELD, null, index, name, null, null);
    }

    public static StructureEdit moveTemplate(String name, int index) {
        return new StructureEdit(StructureEditOp.MOVE_TEMPLATE, null, index, name, null, null);
    }

    public static StructureEdit removeField(String name) {
        return new StructureEdit(StructureEditOp.REMOVE_FIELD, null, null, name, null, null);
    }

    public static StructureEdit removeTemplate(String name) {
        return new StructureEdit(StructureEditOp.REMOVE_TEMPLATE, null, null, name, null, null);
    }
}