; jpackage org.allbinary.logic.visual.dhtml.html
; jclass HtmlTag extends Object
; jfield HtmlTag otherAttributes
Global HtmlTag__sinit% = 0
Function HtmlTag__clinit%()
    If (HtmlTag__sinit <> 0) Then
        Return 0
    EndIf
    HtmlTag__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HtmlTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function HtmlTag__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTag__initFields(this)
    HtmlTag__uset_otherAttributes(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlTag__new_0%()
    Local this%
    HtmlTag__clinit()
    this = jnew(jcid_HtmlTag, jsize_HtmlTag)
    HtmlTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HtmlTag__m_addAttribute_2__pSS%(this%, p_key%, p_value%)
    Local l_key%, l_value%
    l_key = p_key
    l_value = p_value
    jm_put_2__hSS(HtmlTag__uget_otherAttributes(this), l_key, l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

