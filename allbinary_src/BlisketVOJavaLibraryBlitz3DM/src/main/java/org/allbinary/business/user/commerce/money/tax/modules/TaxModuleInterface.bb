; jpackage org.allbinary.business.user.commerce.money.tax.modules
; jinterface TaxModuleInterface
; jabstract TaxModuleInterface getTaxRate_2
; jabstract TaxModuleInterface isValid_2
Global TaxModuleInterface__sinit% = 0
Function TaxModuleInterface__clinit%()
    If (TaxModuleInterface__sinit <> 0) Then
        Return 0
    EndIf
    TaxModuleInterface__sinit = 1
    Return 0
    Return 0
End Function

