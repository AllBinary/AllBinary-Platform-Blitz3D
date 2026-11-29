; jpackage org.allbinary.logic.visual.transform.template.customizer.widgets.logo
; jclass LogoData extends Object
; jfield LogoData NAME IMAGEPATH IMAGEFILENAME IMAGE
Global LogoData__sinit% = 0
Global LogoData__sv_instance% = 0
Function LogoData__sget_instance%()
    LogoData__clinit()
    Return LogoData__sv_instance
    Return 0
End Function
Function LogoData__sset_instance%(v%)
    LogoData__clinit()
    LogoData__sv_instance = v
    Return v
    Return 0
End Function
Function LogoData__clinit%()
    If (LogoData__sinit <> 0) Then
        Return 0
    EndIf
    LogoData__sinit = 1
    Object__clinit()
    LogoData__sv_instance = LogoData__new_0()
    Return 0
    Return 0
End Function
Function LogoData__initFields%(this%)
    LogoData__uset_NAME(this, jr_str(jls_cc671bc81ddb68f9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogoData__uset_IMAGEPATH(this, jr_str(jls_9fddecf5ef1562da))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogoData__uset_IMAGEFILENAME(this, jr_str(jls_5a96f570f1dd8652))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogoData__uset_IMAGE(this, jr_str(jls_f18add6b6068ac99))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogoData__s_getInstance_0%()
    LogoData__clinit()
    Return LogoData__sget_instance()
    Return 0
    Return 0
End Function
Function LogoData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogoData__initFields(this)
    Return 0
    Return 0
End Function
Function LogoData__new_0%()
    Local this%
    LogoData__clinit()
    this = jnew(jcid_LogoData, jsize_LogoData)
    LogoData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_5a96f570f1dd8652 "LOGO_IMAGE_FILE_NAME"
; jstr jls_9fddecf5ef1562da "LOGO_IMAGE_PATH"
; jstr jls_cc671bc81ddb68f9 "LOGO_NAME"
; jstr jls_f18add6b6068ac99 "LOGO_IMAGE"

