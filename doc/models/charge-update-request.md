
# Charge Update Request

Request payload for updating charge metadata.

*This model accepts additional fields of type Object.*

## Structure

`ChargeUpdateRequest`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Metadata` | [`GenericMetadata`](../../doc/models/generic-metadata.md) | Optional | A free-form dictionary for custom metadata (for example `order_id`). Reserved keys: `univapay-name` (consumer name) and `univapay-phone-number` (consumer phone number), passed to payment processors that require them (e.g., konbini, bank transfer). Values that look like numbers may be returned as numbers, even when sent as strings, so read every value as `GenericMetadataValue`. | GenericMetadata getMetadata() | setMetadata(GenericMetadata metadata) |
| `AdditionalProperties` | `Map<String, Object>` | Optional | - | Object getAdditionalProperty(String key) | additionalProperty(String key, Object value) |

## Example

```java
import com.univapay.api.models.ChargeUpdateRequest;
import com.univapay.api.models.GenericMetadata;
import com.univapay.api.models.containers.GenericMetadataValue;

ChargeUpdateRequest chargeUpdateRequest = new ChargeUpdateRequest.Builder()
    .metadata(new GenericMetadata.Builder()
        .orderId(GenericMetadataValue.fromString(
            "12347"
        ))
        .build())
    .build();
```

