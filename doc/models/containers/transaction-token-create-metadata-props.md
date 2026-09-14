
# Transaction Token Create Metadata Props

Alias of GenericMetadataValue, retained because this schema name is part of the published SDK surface. Do not narrow it — see GenericMetadataValue for the contract.

## Class Name

`TransactionTokenCreateMetadataProps`

## Cases

| Type | Factory Method |
|  --- | --- |
| `String` | TransactionTokenCreateMetadataProps.fromString(String string) |
| `int` | TransactionTokenCreateMetadataProps.fromNumber(int number) |
| `double` | TransactionTokenCreateMetadataProps.fromPrecision(double precision) |
| `boolean` | TransactionTokenCreateMetadataProps.fromBoolean(boolean mBoolean) |
| [`List<GenericMetadataArrayItem>`](../../../doc/models/containers/generic-metadata-array-item.md) | TransactionTokenCreateMetadataProps.fromListOfGenericMetadataArrayItem(List<GenericMetadataArrayItem> listOfGenericMetadataArrayItem) |

## String

### Initialization Code

#### Example

```java
TransactionTokenCreateMetadataProps.fromString(
        "sale"
    )
```

## int

### Initialization Code

#### Example

```java
TransactionTokenCreateMetadataProps.fromNumber(
        10
    )
```

## double

### Initialization Code

#### Example

```java
TransactionTokenCreateMetadataProps.fromPrecision(
        10.5D
    )
```

## boolean

### Initialization Code

#### Example

```java
TransactionTokenCreateMetadataProps.fromBoolean(
        true
    )
```

## List<GenericMetadataArrayItem>

### Initialization Code

#### Example

```java
TransactionTokenCreateMetadataProps.fromListOfGenericMetadataArrayItem(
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

