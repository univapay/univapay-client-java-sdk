
# Transaction Token Metadata Additional Properties

Alias of GenericMetadataValue, retained because this schema name is part of the published SDK surface. Do not narrow it — see GenericMetadataValue for the contract.

## Class Name

`TransactionTokenMetadataAdditionalProperties`

## Cases

| Type | Factory Method |
|  --- | --- |
| `String` | TransactionTokenMetadataAdditionalProperties.fromString(String string) |
| `int` | TransactionTokenMetadataAdditionalProperties.fromNumber(int number) |
| `double` | TransactionTokenMetadataAdditionalProperties.fromPrecision(double precision) |
| `boolean` | TransactionTokenMetadataAdditionalProperties.fromBoolean(boolean mBoolean) |
| [`List<GenericMetadataArrayItem>`](../../../doc/models/containers/generic-metadata-array-item.md) | TransactionTokenMetadataAdditionalProperties.fromListOfGenericMetadataArrayItem(List<GenericMetadataArrayItem> listOfGenericMetadataArrayItem) |

## String

### Initialization Code

#### Example

```java
TransactionTokenMetadataAdditionalProperties.fromString(
        "sale"
    )
```

## int

### Initialization Code

#### Example

```java
TransactionTokenMetadataAdditionalProperties.fromNumber(
        10
    )
```

## double

### Initialization Code

#### Example

```java
TransactionTokenMetadataAdditionalProperties.fromPrecision(
        10.5D
    )
```

## boolean

### Initialization Code

#### Example

```java
TransactionTokenMetadataAdditionalProperties.fromBoolean(
        true
    )
```

## List<GenericMetadataArrayItem>

### Initialization Code

#### Example

```java
TransactionTokenMetadataAdditionalProperties.fromListOfGenericMetadataArrayItem(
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

