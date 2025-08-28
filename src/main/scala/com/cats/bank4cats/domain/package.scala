package com.cats.bank4cats.domain

import neotype.*

type Email = Email.Type
object Email extends Newtype[String]:
  override def validate(input: String): Boolean | String =
    if input.isBlank() then "Email should not be empty"
    else true

type Phone = Phone.Type
object Phone extends Newtype[String]:
  override def validate(input: String): Boolean | String =
    if input.isBlank() then "Phone number should not be empty"
    else true

type Address = Address.Type
object Address extends Newtype[String]:
  override def validate(input: String): Boolean | String =
    if input.isBlank() then "Address should not be empty"
    else true

type PostalCode = PostalCode.Type
object PostalCode extends Newtype[String]:
  override def validate(input: String): Boolean | String =
    if input.isBlank() then "Postal code should not be empty"
    else true 
