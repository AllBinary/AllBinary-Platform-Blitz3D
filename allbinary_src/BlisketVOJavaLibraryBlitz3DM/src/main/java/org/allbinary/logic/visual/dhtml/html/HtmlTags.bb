; jpackage org.allbinary.logic.visual.dhtml.html
; jclass HtmlTags extends Object
; jfield HtmlTags htmlTagVector
Global HtmlTags__sinit% = 0
Function HtmlTags__clinit%()
    If (HtmlTags__sinit <> 0) Then
        Return 0
    EndIf
    HtmlTags__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HtmlTags__initFields%(this%)
    Return 0
    Return 0
End Function
Function HtmlTags__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTags__initFields(this)
    HtmlTags__uset_htmlTagVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlTags__new_0%()
    Local this%
    HtmlTags__clinit()
    this = jnew(jcid_HtmlTags, jsize_HtmlTags)
    HtmlTags__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HtmlTags__m_get_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(HtmlTags__uget_htmlTagVector(this), l_index)
    Return 0
    Return 0
End Function
Function HtmlTags__m_add_1__pO%(this%, p_htmlTag%)
    Local l_htmlTag%
    l_htmlTag = p_htmlTag
    jm_add_1__hO(HtmlTags__uget_htmlTagVector(this), l_htmlTag)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlTags__m_size_0%(this%)
    Return jm_size_0(HtmlTags__uget_htmlTagVector(this))
    Return 0
    Return 0
End Function

