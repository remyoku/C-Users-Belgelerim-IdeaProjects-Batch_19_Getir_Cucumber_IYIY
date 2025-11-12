Feature: Getir E2E Test

  @wip
  Scenario: Add to Basket Test
    Given The user opens the Getir apk and enters credentials "hello@getir.com" and "hello"
    Then The user verifies home page with "Dondurma"
    When The user taps basket button
    Then The user verifies that the basket is empty with "There is no result"
    When The user returns to the home page
    Then The user verifies home page with "Dondurma"
    Then The user is able to see all category items and verifies that the number of items are 13
    When The user clicks the "Temel Gıda" category
    When The user adds product with name : "Ürün 57"
    When The user adds product with name : "Ürün 57"
    When The user adds product with name : "Ürün 58"
    When The user adds product with name : "Ürün 60"
    When The user adds product with name : "Ürün 61"
    When The user adds product with name : "Ürün 61"
    When The user adds product with name : "Ürün 64"
    When The user returns to the home page
    When The user clicks the "İçecek" category
    When The user adds product with name : "Ürün 33"
    When The user adds product with name : "Ürün 40"
    When The user adds product with name : "Ürün 40"
    When The user adds product with name : "Ürün 40"
    When The user adds product with name : "Ürün 40"
    When The user taps basket button
    Then The user verifies that "Total Amount : 2905 ₺"
