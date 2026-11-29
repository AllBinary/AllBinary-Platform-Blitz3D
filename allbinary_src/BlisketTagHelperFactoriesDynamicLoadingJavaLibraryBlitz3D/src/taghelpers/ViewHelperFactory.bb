; jpackage taghelpers
; jclass ViewHelperFactory extends Object implements TagHelperFactoryInterface
Global ViewHelperFactory__sinit% = 0
Global ViewHelperFactory__sv_CLASSNAME% = 0
Function ViewHelperFactory__sget_CLASSNAME%()
    ViewHelperFactory__clinit()
    Return ViewHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function ViewHelperFactory__sset_CLASSNAME%(v%)
    ViewHelperFactory__clinit()
    ViewHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global ViewHelperFactory__sv_FACTORYNAME% = 0
Function ViewHelperFactory__sget_FACTORYNAME%()
    ViewHelperFactory__clinit()
    Return ViewHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function ViewHelperFactory__sset_FACTORYNAME%(v%)
    ViewHelperFactory__clinit()
    ViewHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function ViewHelperFactory__clinit%()
    If (ViewHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    ViewHelperFactory__sinit = 1
    Object__clinit()
    ViewHelperFactory__sv_CLASSNAME = jr_str(jls_8efb3672550e8323)
    ViewHelperFactory__sv_FACTORYNAME = jr_str(jls_57123c4d01a73784)
    Return 0
    Return 0
End Function
Function ViewHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ViewHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ViewHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ViewHelperFactory__new_0%()
    Local this%
    ViewHelperFactory__clinit()
    this = jnew(jcid_ViewHelperFactory, jsize_ViewHelperFactory)
    ViewHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ViewHelperFactory__m_getInstance_2__pOO%(this%, p_propertiesHashMap%, p_pageContext%)
    Local l_propertiesHashMap%, l_pageContext%
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(ViewHelperFactory__uget_FACTORYNAME(this), ViewHelperFactory__uget_CLASSNAME(this), l_propertiesHashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_57123c4d01a73784 "taghelpers.ViewHelperFactory"
; jstr jls_8efb3672550e8323 "taghelpers.ViewHelper"

