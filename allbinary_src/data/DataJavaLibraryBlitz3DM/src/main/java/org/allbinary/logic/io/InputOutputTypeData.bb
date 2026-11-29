; jpackage org.allbinary.logic.io
; jclass InputOutputTypeData extends Object
; jfield InputOutputTypeData NAME FILE RESPONSE DB JSP JSP_FRAGMENT PHP ASP PL DEFAULT DEFAULT_FRAGMENT
Global InputOutputTypeData__sinit% = 0
Global InputOutputTypeData__sv_instance% = 0
Function InputOutputTypeData__sget_instance%()
    InputOutputTypeData__clinit()
    Return InputOutputTypeData__sv_instance
    Return 0
End Function
Function InputOutputTypeData__sset_instance%(v%)
    InputOutputTypeData__clinit()
    InputOutputTypeData__sv_instance = v
    Return v
    Return 0
End Function
Function InputOutputTypeData__clinit%()
    If (InputOutputTypeData__sinit <> 0) Then
        Return 0
    EndIf
    InputOutputTypeData__sinit = 1
    Object__clinit()
    InputOutputTypeData__sv_instance = InputOutputTypeData__new_0()
    Return 0
    Return 0
End Function
Function InputOutputTypeData__initFields%(this%)
    InputOutputTypeData__uset_NAME(this, jr_str(jls_d3ad4f37f6ec2c3f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputOutputTypeData__uset_FILE(this, jr_str(jls_26b2cab809305b87))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputOutputTypeData__uset_RESPONSE(this, jr_str(jls_fc5dd34d872ee585))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputOutputTypeData__uset_DB(this, jr_str(jls_e71a530fb45be8a0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputOutputTypeData__uset_JSP(this, jr_str(jls_ec407cce6b649daa))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputOutputTypeData__uset_JSP_FRAGMENT(this, jr_str(jls_6b2902cfac6a82ba))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputOutputTypeData__uset_PHP(this, jr_str(jls_e1bfd762321e409c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputOutputTypeData__uset_ASP(this, jr_str(jls_9451810adcc13a25))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputOutputTypeData__uset_PL(this, jr_str(jls_288404204e3d4522))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputOutputTypeData__uset_DEFAULT(this, InputOutputTypeData__uget_JSP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputOutputTypeData__uset_DEFAULT_FRAGMENT(this, InputOutputTypeData__uget_JSP_FRAGMENT(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputOutputTypeData__s_getInstance_0%()
    InputOutputTypeData__clinit()
    Return InputOutputTypeData__sget_instance()
    Return 0
    Return 0
End Function
Function InputOutputTypeData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputOutputTypeData__initFields(this)
    Return 0
    Return 0
End Function
Function InputOutputTypeData__new_0%()
    Local this%
    InputOutputTypeData__clinit()
    this = jnew(jcid_InputOutputTypeData, jsize_InputOutputTypeData)
    InputOutputTypeData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_26b2cab809305b87 "INPUT_OUTPUT_TYPE_FILE"
; jstr jls_288404204e3d4522 "pl"
; jstr jls_6b2902cfac6a82ba "jspf"
; jstr jls_9451810adcc13a25 "asp"
; jstr jls_d3ad4f37f6ec2c3f "INPUT_OUTPUT_TYPE_NAME"
; jstr jls_e1bfd762321e409c "php"
; jstr jls_e71a530fb45be8a0 "INPUT_OUTPUT_TYPE_DB"
; jstr jls_ec407cce6b649daa "jsp"
; jstr jls_fc5dd34d872ee585 "INPUT_OUTPUT_TYPE_RESPONSE"

