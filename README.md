# AutomationExercise Min Price Product Automation

## Introduction

This project is a Selenium TestNG automation framework for [AutomationExercise](https://automationexercise.com/). It automates a complete e-commerce purchase flow using Selenium WebDriver, TestNG, Page Object Model, Extent Reports, and TestNG Listeners.

## Intuition

The main idea is to simulate a real user purchase journey. The test logs in, navigates to the Products page, captures product names and prices, finds the product with the minimum price, adds it to the cart, completes checkout and payment, verifies order placement, and downloads the invoice.

The framework uses reusable Page Object classes, config-driven test data, step-level Extent Report logging, and screenshot capture on failure.

## Test Result

The end-to-end purchase flow was executed successfully.

```text
Total tests run: 1
Passes: 1
Failures: 0
Skips: 0
