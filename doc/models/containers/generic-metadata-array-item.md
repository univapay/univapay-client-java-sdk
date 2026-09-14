
# Generic Metadata Array Item

An element of an array-valued metadata property: a string, number, boolean, or null. Nested objects and nested arrays are not allowed.

## Class Name

`GenericMetadataArrayItem`

## Cases

| Type | Factory Method |
|  --- | --- |
| `String` | GenericMetadataArrayItem.fromString(String string) |
| `int` | GenericMetadataArrayItem.fromNumber(int number) |
| `double` | GenericMetadataArrayItem.fromPrecision(double precision) |
| `boolean` | GenericMetadataArrayItem.fromBoolean(boolean mBoolean) |

## String

### Initialization Code

#### Example

```java
GenericMetadataArrayItem.fromString(
        "sale"
    )
```

## int

### Initialization Code

#### Example

```java
GenericMetadataArrayItem.fromNumber(
        10
    )
```

## double

### Initialization Code

#### Example

```java
GenericMetadataArrayItem.fromPrecision(
        10.5D
    )
```

## boolean

### Initialization Code

#### Example

```java
GenericMetadataArrayItem.fromBoolean(
        true
    )
```

