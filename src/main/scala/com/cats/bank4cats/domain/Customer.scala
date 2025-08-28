package com.cats.bank4cats.domain

final case class Customer(
  id: Customer.Id,
  number: Customer.Number,
  email: Email,
  phone: Phone,
  address: Address,
  postalCode: PostalCode,
  status: Customer.Status,
  customerType: Customer.CustomerType,
  identityType: Customer.IdentityType,
)

object Customer:

  import neotype.*

  type Id = Id.Type
  object Id extends Newtype[String]:
    override def validate(input: String): Boolean | String =
      if input.isBlank() then "Id should not be empty"
      else true

  type Number = Number.Type
  object Number extends Newtype[String]:
    override def validate(input: String): Boolean | String =
      if input.isBlank() then "Customer number should not be empty"
      else if input.length() > 50 then "Customer number must not exceed 50 characters"
      else true

  enum CustomerType:
    case Personal, Corporate

  enum Status:
    case Active, Inactive, Closed, Frozen

  enum IdentityType:
    case KTP, Passport, SIM
