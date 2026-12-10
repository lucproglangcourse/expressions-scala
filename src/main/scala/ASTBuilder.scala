package edu.luc.cs.laufer.cs371.expressions

import Expr.*

object ASTBuilder extends ExprParser[Expr]:

  override def onExpr: Expr ~ Option[String ~ Expr] => Expr =
    case l ~ None          => l
    case l ~ Some("+" ~ r) => Plus(l, r)
    case l ~ Some("-" ~ r) => Minus(l, r)
    case _ ~ Some(op ~ _)  => throw IllegalArgumentException(s"Unknown additive operator: $op")

  override def onTerm: Expr ~ Option[String ~ Expr] => Expr =
    case l ~ None          => l
    case l ~ Some("*" ~ r) => Times(l, r)
    case l ~ Some("/" ~ r) => Div(l, r)
    case l ~ Some("%" ~ r) => Mod(l, r)
    case _ ~ Some(op ~ _) => throw IllegalArgumentException(s"Unknown multiplicative operator: $op")

  override def onNumber = Constant.apply compose (_.toInt)

  override def onPlusFactor = identity

  override def onMinusFactor = UMinus.apply

  override def onParenExpr = identity

end ASTBuilder
