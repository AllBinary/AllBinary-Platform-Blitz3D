; jpackage org.allbinary.logic.visual.transform.template.customizer.widgets.title
; jclass TitleData extends Object
; jfield TitleData NAME TEXT VIEWNAMEKEY MAXLEN
Global TitleData__sinit% = 0
Global TitleData__sv_instance% = 0
Function TitleData__sget_instance%()
    TitleData__clinit()
    Return TitleData__sv_instance
    Return 0
End Function
Function TitleData__sset_instance%(v%)
    TitleData__clinit()
    TitleData__sv_instance = v
    Return v
    Return 0
End Function
Function TitleData__clinit%()
    If (TitleData__sinit <> 0) Then
        Return 0
    EndIf
    TitleData__sinit = 1
    Object__clinit()
    TitleData__sv_instance = TitleData__new_0()
    Return 0
    Return 0
End Function
Function TitleData__initFields%(this%)
    TitleData__uset_NAME(this, jr_str(jls_fbb800e1b728e95f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TitleData__uset_TEXT(this, jr_str(jls_08f7fd4d6c0985f3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TitleData__uset_VIEWNAMEKEY(this, jr_str(jls_b78a322350389672))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TitleData__uset_MAXLEN(this, 255)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TitleData__s_getInstance_0%()
    TitleData__clinit()
    Return TitleData__sget_instance()
    Return 0
    Return 0
End Function
Function TitleData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TitleData__initFields(this)
    Return 0
    Return 0
End Function
Function TitleData__new_0%()
    Local this%
    TitleData__clinit()
    this = jnew(jcid_TitleData, jsize_TitleData)
    TitleData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_08f7fd4d6c0985f3 "TITLE_TEXT"
; jstr jls_b78a322350389672 "Title"
; jstr jls_fbb800e1b728e95f "TITLE_NAME"

