# Lab 9 Interfaces

## 1. What is the difference between extends and implements ?

Extends is used when a subclass inherits fields and methods from a superclass.
Implements is used when a class implements an interface and provides implementation for its methods.

## 2. Why is Invoice not a subclass of Product? Why can both Book and Invoice implement Printable ?

Because Invoice isn't a type of Product.
Both Book and Invoice can implement Printable because they don't have to be related with each other to implement the same interface.

## 3. Why does Java reject first.calculatePrice() when first is declared as Printable?

Because first's reference type is Printable, and Printable interface doesn't declare calculatePrice() method.
The compiler checks methods availability using the reference type.

## 4. How does the loop in DisplayService select the correct method for each object ?

Because each class provides its own implementation of getDisplayText() method.
Java selects the correct implementation depending on the actual object type at runtime.

## 5. What error did you observe when you removed the interface method from Invoice, and why ?

Compilation error, because Invoice implements Printable interface and 
has to provide implementation of getDisplayText() method.

## 6. Why could you add Customer without modifying DisplayService ?

Because DisplayService works with Printable reference type and Customer implements Printable interface.
That's why we can add Customer object to the existing ArrayList without changing DisplayService.

