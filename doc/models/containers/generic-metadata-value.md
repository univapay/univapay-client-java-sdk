
# Generic Metadata Value

Allowed values for metadata properties. Values may be a string, number, boolean, null, or an array of any of the above — but not a nested object; the server rejects metadata whose direct property values are JSON objects.

## Class Name

`GenericMetadataValue`

## Cases

| Type | Factory Method |
|  --- | --- |
| `String` | GenericMetadataValue.fromString(String string) |
| `int` | GenericMetadataValue.fromNumber(int number) |
| `double` | GenericMetadataValue.fromPrecision(double precision) |
| `boolean` | GenericMetadataValue.fromBoolean(boolean mBoolean) |
| [`List<GenericMetadataArrayItem>`](../../../doc/models/containers/generic-metadata-array-item.md) | GenericMetadataValue.fromListOfGenericMetadataArrayItem(List<GenericMetadataArrayItem> listOfGenericMetadataArrayItem) |

## String

### Initialization Code

#### Example

```java
GenericMetadataValue.fromString(
        "sale"
    )
```

## int

### Initialization Code

#### Example

```java
GenericMetadataValue.fromNumber(
        10
    )
```

## double

### Initialization Code

#### Example

```java
GenericMetadataValue.fromPrecision(
        10.5D
    )
```

## boolean

### Initialization Code

#### Example

```java
GenericMetadataValue.fromBoolean(
        true
    )
```

## List<GenericMetadataArrayItem>

### Initialization Code

#### Example

```java
GenericMetadataValue.fromListOfGenericMetadataArrayItem(
        Arrays.asList(
            GenericMetadataArrayItem.fromString(
                "sale"
            ),
            GenericMetadataArrayItem.fromString(
                "promo"
            )
        )
    )
```

