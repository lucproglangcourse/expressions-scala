package edu.luc.cs.laufer.cs371.expressions

import TestFixtures.*

object MainCombinatorParser:
  def main(args: Array[String]): Unit =
    val parsedExpr = ASTBuilder.parseAll(ASTBuilder.expr, complex1string)
    println(parsedExpr.get)
    println(complex1)
    println(parsedExpr.get == complex1)
    println(behaviors.evaluate(parsedExpr.get))
end MainCombinatorParser

/** Checks parsing against a known expression tree. */
class TestCombinatorParser extends munit.FunSuite:
  val parsedExpr = ASTBuilder.parseAll(ASTBuilder.expr, complex1string)
  val parsedExpr2 = ASTBuilder.parseAll(ASTBuilder.expr, complex1string2)
  test("parser works 1"):
    assert(parsedExpr.get == complex1)
  test("parser works 2"):
    assert(parsedExpr2.get == complex1)
end TestCombinatorParser
