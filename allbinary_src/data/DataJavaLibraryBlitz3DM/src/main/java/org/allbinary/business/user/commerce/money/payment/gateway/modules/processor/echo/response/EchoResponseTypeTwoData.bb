; jpackage org.allbinary.business.user.commerce.money.payment.gateway.modules.processor.echo.response
; jclass EchoResponseTypeTwoData extends Object
Global EchoResponseTypeTwoData__sinit% = 0
Global EchoResponseTypeTwoData__sv_NAME% = 0
Function EchoResponseTypeTwoData__sget_NAME%()
    EchoResponseTypeTwoData__clinit()
    Return EchoResponseTypeTwoData__sv_NAME
    Return 0
End Function
Function EchoResponseTypeTwoData__sset_NAME%(v%)
    EchoResponseTypeTwoData__clinit()
    EchoResponseTypeTwoData__sv_NAME = v
    Return v
    Return 0
End Function
Function EchoResponseTypeTwoData__clinit%()
    If (EchoResponseTypeTwoData__sinit <> 0) Then
        Return 0
    EndIf
    EchoResponseTypeTwoData__sinit = 1
    Object__clinit()
    EchoResponseTypeTwoData__sv_NAME = jr_str(jls_f4393aa491de31ce)
    Return 0
    Return 0
End Function
Function EchoResponseTypeTwoData__initFields%(this%)
    Return 0
    Return 0
End Function
Function EchoResponseTypeTwoData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EchoResponseTypeTwoData__initFields(this)
    Return 0
    Return 0
End Function
Function EchoResponseTypeTwoData__new_0%()
    Local this%
    EchoResponseTypeTwoData__clinit()
    this = jnew(jcid_EchoResponseTypeTwoData, jsize_EchoResponseTypeTwoData)
    EchoResponseTypeTwoData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_f4393aa491de31ce "ECHOTYPE2"

