; jpackage org.allbinary.business.user.commerce.money.payment.gateway.modules.processor.echo.response
; jclass EchoResponseTypeThreeData extends Object
Global EchoResponseTypeThreeData__sinit% = 0
Global EchoResponseTypeThreeData__sv_NAME% = 0
Function EchoResponseTypeThreeData__sget_NAME%()
    EchoResponseTypeThreeData__clinit()
    Return EchoResponseTypeThreeData__sv_NAME
    Return 0
End Function
Function EchoResponseTypeThreeData__sset_NAME%(v%)
    EchoResponseTypeThreeData__clinit()
    EchoResponseTypeThreeData__sv_NAME = v
    Return v
    Return 0
End Function
Function EchoResponseTypeThreeData__clinit%()
    If (EchoResponseTypeThreeData__sinit <> 0) Then
        Return 0
    EndIf
    EchoResponseTypeThreeData__sinit = 1
    Object__clinit()
    EchoResponseTypeThreeData__sv_NAME = jr_str(jls_16c0147ce2fe26e0)
    Return 0
    Return 0
End Function
Function EchoResponseTypeThreeData__initFields%(this%)
    Return 0
    Return 0
End Function
Function EchoResponseTypeThreeData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EchoResponseTypeThreeData__initFields(this)
    Return 0
    Return 0
End Function
Function EchoResponseTypeThreeData__new_0%()
    Local this%
    EchoResponseTypeThreeData__clinit()
    this = jnew(jcid_EchoResponseTypeThreeData, jsize_EchoResponseTypeThreeData)
    EchoResponseTypeThreeData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_16c0147ce2fe26e0 "ECHOTYPE3"

