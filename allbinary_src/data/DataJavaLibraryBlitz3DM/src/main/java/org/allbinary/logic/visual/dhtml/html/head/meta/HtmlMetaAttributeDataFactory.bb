; jpackage org.allbinary.logic.visual.dhtml.html.head.meta
; jclass HtmlMetaAttributeDataFactory extends Object
; jfield HtmlMetaAttributeDataFactory NAME HTTP_EQUIV CONTENT
Global HtmlMetaAttributeDataFactory__sinit% = 0
Global HtmlMetaAttributeDataFactory__sv_instance% = 0
Function HtmlMetaAttributeDataFactory__sget_instance%()
    HtmlMetaAttributeDataFactory__clinit()
    Return HtmlMetaAttributeDataFactory__sv_instance
    Return 0
End Function
Function HtmlMetaAttributeDataFactory__sset_instance%(v%)
    HtmlMetaAttributeDataFactory__clinit()
    HtmlMetaAttributeDataFactory__sv_instance = v
    Return v
    Return 0
End Function
Function HtmlMetaAttributeDataFactory__clinit%()
    If (HtmlMetaAttributeDataFactory__sinit <> 0) Then
        Return 0
    EndIf
    HtmlMetaAttributeDataFactory__sinit = 1
    Object__clinit()
    HtmlMetaAttributeDataFactory__sv_instance = HtmlMetaAttributeDataFactory__new_0()
    Return 0
    Return 0
End Function
Function HtmlMetaAttributeDataFactory__initFields%(this%)
    HtmlMetaAttributeDataFactory__uset_NAME(this, HtmlMetaAttributeData__new_2(0, jr_str(jls_d55a0f7cd300d6f2)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlMetaAttributeDataFactory__uset_HTTP_EQUIV(this, HtmlMetaAttributeData__new_2(1, jr_str(jls_8f879e722b7cdd99)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlMetaAttributeDataFactory__uset_CONTENT(this, HtmlMetaAttributeData__new_2(2, jr_str(jls_fcc1bfc5b546e144)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlMetaAttributeDataFactory__s_getInstance_0%()
    HtmlMetaAttributeDataFactory__clinit()
    Return HtmlMetaAttributeDataFactory__sget_instance()
    Return 0
    Return 0
End Function
Function HtmlMetaAttributeDataFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlMetaAttributeDataFactory__initFields(this)
    Return 0
    Return 0
End Function
Function HtmlMetaAttributeDataFactory__new_0%()
    Local this%
    HtmlMetaAttributeDataFactory__clinit()
    this = jnew(jcid_HtmlMetaAttributeDataFactory, jsize_HtmlMetaAttributeDataFactory)
    HtmlMetaAttributeDataFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_8f879e722b7cdd99 "HTMLMETA_ATTRIBUTE_HTTPEQUIV"
; jstr jls_d55a0f7cd300d6f2 "HTMLMETA_ATTRIBUTE_NAME"
; jstr jls_fcc1bfc5b546e144 "HTMLMETA_ATTRIBUTE_CONTENT"

