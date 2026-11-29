; jpackage org.allbinary.logic.visual.dhtml.style.css.property.font
; jclass FontFamilyData extends Object
; jfield FontFamilyData NAME VALUE
Global FontFamilyData__sinit% = 0
Global FontFamilyData__sv_instance% = 0
Function FontFamilyData__sget_instance%()
    FontFamilyData__clinit()
    Return FontFamilyData__sv_instance
    Return 0
End Function
Function FontFamilyData__sset_instance%(v%)
    FontFamilyData__clinit()
    FontFamilyData__sv_instance = v
    Return v
    Return 0
End Function
Function FontFamilyData__clinit%()
    If (FontFamilyData__sinit <> 0) Then
        Return 0
    EndIf
    FontFamilyData__sinit = 1
    Object__clinit()
    FontFamilyData__sv_instance = FontFamilyData__new_0()
    Return 0
    Return 0
End Function
Function FontFamilyData__initFields%(this%)
    FontFamilyData__uset_NAME(this, jr_str(jls_0cdc2b77739189cc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FontFamilyData__uset_VALUE(this, jr_str(jls_1c0d3f7faf5852ff))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FontFamilyData__s_getInstance_0%()
    FontFamilyData__clinit()
    Return FontFamilyData__sget_instance()
    Return 0
    Return 0
End Function
Function FontFamilyData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FontFamilyData__initFields(this)
    Return 0
    Return 0
End Function
Function FontFamilyData__new_0%()
    Local this%
    FontFamilyData__clinit()
    this = jnew(jcid_FontFamilyData, jsize_FontFamilyData)
    FontFamilyData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_0cdc2b77739189cc "FONT_FAMILY_NAME"
; jstr jls_1c0d3f7faf5852ff "font-family"

