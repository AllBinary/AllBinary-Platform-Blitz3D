; jpackage admin.taghelpers
; jclass TagHelperFactory extends Object implements TagHelperFactoryInterface
; jfield TagHelperFactory commonStrings
Global TagHelperFactory__sinit% = 0
Function TagHelperFactory__clinit%()
    If (TagHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    TagHelperFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TagHelperFactory__initFields%(this%)
    TagHelperFactory__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TagHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TagHelperFactory__initFields(this)
    Return 0
End Function
Function TagHelperFactory__new_0%()
    Local this%
    TagHelperFactory__clinit()
    this = jnew(jcid_TagHelperFactory, jsize_TagHelperFactory)
    TagHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TagHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

