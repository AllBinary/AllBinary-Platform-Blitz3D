; jpackage org.allbinary.logic.visual.dhtml.html.head.meta
; jclass HtmlMetaAttributesData extends Object
; jfield HtmlMetaAttributesData NAME_VALUE HTTP_EQUIV_VALUE
Global HtmlMetaAttributesData__sinit% = 0
Global HtmlMetaAttributesData__sv_instance% = 0
Function HtmlMetaAttributesData__sget_instance%()
    HtmlMetaAttributesData__clinit()
    Return HtmlMetaAttributesData__sv_instance
    Return 0
End Function
Function HtmlMetaAttributesData__sset_instance%(v%)
    HtmlMetaAttributesData__clinit()
    HtmlMetaAttributesData__sv_instance = v
    Return v
    Return 0
End Function
Function HtmlMetaAttributesData__clinit%()
    If (HtmlMetaAttributesData__sinit <> 0) Then
        Return 0
    EndIf
    HtmlMetaAttributesData__sinit = 1
    Object__clinit()
    HtmlMetaAttributesData__sv_instance = HtmlMetaAttributesData__new_0()
    Return 0
    Return 0
End Function
Function HtmlMetaAttributesData__initFields%(this%)
    HtmlMetaAttributesData__uset_NAME_VALUE(this, jr_str(jls_b068931cc450442b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlMetaAttributesData__uset_HTTP_EQUIV_VALUE(this, jr_str(jls_62442550ba331bf5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlMetaAttributesData__s_getInstance_0%()
    HtmlMetaAttributesData__clinit()
    Return HtmlMetaAttributesData__sget_instance()
    Return 0
    Return 0
End Function
Function HtmlMetaAttributesData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlMetaAttributesData__initFields(this)
    Return 0
    Return 0
End Function
Function HtmlMetaAttributesData__new_0%()
    Local this%
    HtmlMetaAttributesData__clinit()
    this = jnew(jcid_HtmlMetaAttributesData, jsize_HtmlMetaAttributesData)
    HtmlMetaAttributesData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_62442550ba331bf5 "http-equiv"
; jstr jls_b068931cc450442b "name"

