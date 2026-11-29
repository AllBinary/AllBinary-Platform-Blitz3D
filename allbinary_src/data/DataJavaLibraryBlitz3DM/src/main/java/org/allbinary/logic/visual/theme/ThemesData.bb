; jpackage org.allbinary.logic.visual.theme
; jclass ThemesData extends Object
; jfield ThemesData NAME
Global ThemesData__sinit% = 0
Global ThemesData__sv_instance% = 0
Function ThemesData__sget_instance%()
    ThemesData__clinit()
    Return ThemesData__sv_instance
    Return 0
End Function
Function ThemesData__sset_instance%(v%)
    ThemesData__clinit()
    ThemesData__sv_instance = v
    Return v
    Return 0
End Function
Function ThemesData__clinit%()
    If (ThemesData__sinit <> 0) Then
        Return 0
    EndIf
    ThemesData__sinit = 1
    Object__clinit()
    ThemesData__sv_instance = ThemesData__new_0()
    Return 0
    Return 0
End Function
Function ThemesData__initFields%(this%)
    ThemesData__uset_NAME(this, jr_str(jls_91a2cdeb033da6b9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ThemesData__s_getInstance_0%()
    ThemesData__clinit()
    Return ThemesData__sget_instance()
    Return 0
    Return 0
End Function
Function ThemesData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThemesData__initFields(this)
    Return 0
    Return 0
End Function
Function ThemesData__new_0%()
    Local this%
    ThemesData__clinit()
    this = jnew(jcid_ThemesData, jsize_ThemesData)
    ThemesData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_91a2cdeb033da6b9 "THEMES_NAME"

