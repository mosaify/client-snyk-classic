package dev.mosaify.client.snyk.model.response.serialization

import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.json.*

public object FlexibleStringListSerializer :
    JsonTransformingSerializer<List<String>>(ListSerializer(String.serializer())) {
    override fun transformDeserialize(element: JsonElement): JsonElement =
        when (element) {
            is JsonPrimitive -> if (element.jsonPrimitive.isString && element.jsonPrimitive.content.isNotEmpty())
                JsonArray(listOf(element))
            else
                JsonArray(emptyList())

            else -> element
        }
}
