# SOLID Principles

This repository contains simple Java examples demonstrating the SOLID principles.

What is SOLID?
SOLID is a set of a few design principles that help create software that is:
- easier to understand
- easier to change
- easier to test
- increases cohesion
- reduces coupling.

## 1️⃣  SRP — Single Responsibility Principle

- Each class has a single responsibility.
- High cohesion.
- One class doesnt handles user logic, validation, email, logging, etc...

## 2️⃣ OCP — Open / Closed Principle

- Software entities should be open for extension, but closed for modification.

## 3️⃣ LSP — Liskov Substitution Principle

- If class B extends (or implements) class A, B must honor all the behavior promised by A.
- LSP = Polymorphism without surprises
- Implement an interface only if you can respect 100% of its contract.

## 4️⃣ ISP — Interface Segregation Principle

- Clients should not be forced to depend on methods they do not use.

## 5️⃣ DIP — Dependency Inversion Principle

- Service modules should depend on abstractions (interfaces), not concrete classes.