; jpackage org.allbinary.business.user.commerce.money.payment.gateway.modules.processor.echo.response
; jclass EchoResponseTypeOneData extends Object
Global EchoResponseTypeOneData__sinit% = 0
Global EchoResponseTypeOneData__sv_NAME% = 0
Function EchoResponseTypeOneData__sget_NAME%()
    EchoResponseTypeOneData__clinit()
    Return EchoResponseTypeOneData__sv_NAME
    Return 0
End Function
Function EchoResponseTypeOneData__sset_NAME%(v%)
    EchoResponseTypeOneData__clinit()
    EchoResponseTypeOneData__sv_NAME = v
    Return v
    Return 0
End Function
Function EchoResponseTypeOneData__clinit%()
    If (EchoResponseTypeOneData__sinit <> 0) Then
        Return 0
    EndIf
    EchoResponseTypeOneData__sinit = 1
    Object__clinit()
    EchoResponseTypeOneData__sv_NAME = jr_str(jls_1fbe69d232b73c97)
    Return 0
    Return 0
End Function
Function EchoResponseTypeOneData__initFields%(this%)
    Return 0
    Return 0
End Function
Function EchoResponseTypeOneData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EchoResponseTypeOneData__initFields(this)
    Return 0
    Return 0
End Function
Function EchoResponseTypeOneData__new_0%()
    Local this%
    EchoResponseTypeOneData__clinit()
    this = jnew(jcid_EchoResponseTypeOneData, jsize_EchoResponseTypeOneData)
    EchoResponseTypeOneData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_1fbe69d232b73c97 "ECHOTYPE1"

