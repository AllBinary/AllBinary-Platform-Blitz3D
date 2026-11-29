; jpackage org.allbinary.logic.visual.theme
; jclass ThemeData extends Object
; jfield ThemeData NAME PATH PREVIEW_IMAGE_NAME PREVIEW_IMAGE_PATH
Global ThemeData__sinit% = 0
Global ThemeData__sv_instance% = 0
Function ThemeData__sget_instance%()
    ThemeData__clinit()
    Return ThemeData__sv_instance
    Return 0
End Function
Function ThemeData__sset_instance%(v%)
    ThemeData__clinit()
    ThemeData__sv_instance = v
    Return v
    Return 0
End Function
Function ThemeData__clinit%()
    If (ThemeData__sinit <> 0) Then
        Return 0
    EndIf
    ThemeData__sinit = 1
    Object__clinit()
    ThemeData__sv_instance = ThemeData__new_0()
    Return 0
    Return 0
End Function
Function ThemeData__initFields%(this%)
    ThemeData__uset_NAME(this, jr_str(jls_eb2eb85366c0cfae))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThemeData__uset_PATH(this, jr_str(jls_ff717d402b68eb09))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThemeData__uset_PREVIEW_IMAGE_NAME(this, jr_str(jls_e33869b09d60f9ac))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThemeData__uset_PREVIEW_IMAGE_PATH(this, jr_str(jls_f08cff9158553b8b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ThemeData__s_getInstance_0%()
    ThemeData__clinit()
    Return ThemeData__sget_instance()
    Return 0
    Return 0
End Function
Function ThemeData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThemeData__initFields(this)
    Return 0
    Return 0
End Function
Function ThemeData__new_0%()
    Local this%
    ThemeData__clinit()
    this = jnew(jcid_ThemeData, jsize_ThemeData)
    ThemeData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_e33869b09d60f9ac "THEME_PREVIEW_IMAGE_NAME"
; jstr jls_eb2eb85366c0cfae "THEME_NAME"
; jstr jls_f08cff9158553b8b "THEME_PREVIEW_IMAGE_PATH"
; jstr jls_ff717d402b68eb09 "THEME_PATH"

