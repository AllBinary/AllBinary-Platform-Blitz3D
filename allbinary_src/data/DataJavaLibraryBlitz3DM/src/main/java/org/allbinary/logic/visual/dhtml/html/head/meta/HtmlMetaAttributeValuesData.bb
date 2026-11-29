; jpackage org.allbinary.logic.visual.dhtml.html.head.meta
; jclass HtmlMetaAttributeValuesData extends Object
; jfield HtmlMetaAttributeValuesData ABSTRACT DESCRIPTION KEYWORDS
Global HtmlMetaAttributeValuesData__sinit% = 0
Global HtmlMetaAttributeValuesData__sv_instance% = 0
Function HtmlMetaAttributeValuesData__sget_instance%()
    HtmlMetaAttributeValuesData__clinit()
    Return HtmlMetaAttributeValuesData__sv_instance
    Return 0
End Function
Function HtmlMetaAttributeValuesData__sset_instance%(v%)
    HtmlMetaAttributeValuesData__clinit()
    HtmlMetaAttributeValuesData__sv_instance = v
    Return v
    Return 0
End Function
Function HtmlMetaAttributeValuesData__clinit%()
    If (HtmlMetaAttributeValuesData__sinit <> 0) Then
        Return 0
    EndIf
    HtmlMetaAttributeValuesData__sinit = 1
    Object__clinit()
    HtmlMetaAttributeValuesData__sv_instance = HtmlMetaAttributeValuesData__new_0()
    Return 0
    Return 0
End Function
Function HtmlMetaAttributeValuesData__initFields%(this%)
    HtmlMetaAttributeValuesData__uset_ABSTRACT(this, jr_str(jls_ce28071e1a0424ba))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlMetaAttributeValuesData__uset_DESCRIPTION(this, jr_str(jls_67daf92c833c41c9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlMetaAttributeValuesData__uset_KEYWORDS(this, jr_str(jls_59aeb2c9970b7b25))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlMetaAttributeValuesData__s_getInstance_0%()
    HtmlMetaAttributeValuesData__clinit()
    Return HtmlMetaAttributeValuesData__sget_instance()
    Return 0
    Return 0
End Function
Function HtmlMetaAttributeValuesData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlMetaAttributeValuesData__initFields(this)
    Return 0
    Return 0
End Function
Function HtmlMetaAttributeValuesData__new_0%()
    Local this%
    HtmlMetaAttributeValuesData__clinit()
    this = jnew(jcid_HtmlMetaAttributeValuesData, jsize_HtmlMetaAttributeValuesData)
    HtmlMetaAttributeValuesData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_59aeb2c9970b7b25 "keywords"
; jstr jls_67daf92c833c41c9 "description"
; jstr jls_ce28071e1a0424ba "abstract"

