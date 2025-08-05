Enums in Java provide several advantages over using a normal class with constants. Here's a detailed comparison:

### 1. Type Safety

Enums: Provide compile-time type safety. When you use Gender.FEMALE, the compiler ensures you can't assign an invalid value to a variable of type Gender.
```
Gender size = Gender.MALE; // Valid
size = "other"; // Compile-time error
```
Class with Constants: Does not provide type safety. You can accidentally assign an invalid string to a variable intended for size.
```
String size = GenderConstants.MALE; // Valid
size = "other"; // No error, even if unintended
```
### 2. Better Readability

```
Gender size = Gender.MALE;
```
```
String size = GenderConstants.MALE;
```