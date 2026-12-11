
# Generic Metadata

A free-form dictionary for custom metadata (for example `order_id`). Reserved keys: `univapay-name` (consumer name) and `univapay-phone-number` (consumer phone number), passed to payment processors that require them (e.g., konbini, bank transfer). Values that look like numbers may be returned as numbers, even when sent as strings, so read every value as `GenericMetadataValue`.

*This model accepts additional fields of type [GenericMetadataValue](../../doc/models/containers/generic-metadata-value.md).*

## Structure

`GenericMetadata`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `OrderId` | [`GenericMetadataValue`](../../doc/models/containers/generic-metadata-value.md) | Optional | Allowed values for metadata properties. Values may be a string, number, boolean, null, or an array of any of the above — but not a nested object; the server rejects metadata whose direct property values are JSON objects. | GenericMetadataValue getOrderId() | setOrderId(GenericMetadataValue orderId) |
| `UnivapayName` | [`GenericMetadataValue`](../../doc/models/containers/generic-metadata-value.md) | Optional | Allowed values for metadata properties. Values may be a string, number, boolean, null, or an array of any of the above — but not a nested object; the server rejects metadata whose direct property values are JSON objects. | GenericMetadataValue getUnivapayName() | setUnivapayName(GenericMetadataValue univapayName) |
| `UnivapayPhoneNumber` | [`GenericMetadataValue`](../../doc/models/containers/generic-metadata-value.md) | Optional | Allowed values for metadata properties. Values may be a string, number, boolean, null, or an array of any of the above — but not a nested object; the server rejects metadata whose direct property values are JSON objects. | GenericMetadataValue getUnivapayPhoneNumber() | setUnivapayPhoneNumber(GenericMetadataValue univapayPhoneNumber) |
| `AdditionalProperties` | [`Map<String, GenericMetadataValue>`](../../doc/models/containers/generic-metadata-value.md) | Optional | Allowed values for metadata properties. Values may be a string, number, boolean, null, or an array of any of the above — but not a nested object; the server rejects metadata whose direct property values are JSON objects. | GenericMetadataValue getAdditionalProperty(String key) | additionalProperty(String key, GenericMetadataValue value) |

## Example

```java
import com.univapay.api.models.GenericMetadata;
import com.univapay.api.models.containers.GenericMetadataValue;

GenericMetadata genericMetadata = new GenericMetadata.Builder()
    .orderId(GenericMetadataValue.fromString(
        "12345"
    ))
    .build();
```

