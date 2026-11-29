; jpackage admin.taghelpers
; jclass XmlOptionItemsHelperFactory extends Object implements TagHelperFactoryInterface
Global XmlOptionItemsHelperFactory__sinit% = 0
Global XmlOptionItemsHelperFactory__sv_CLASSNAME% = 0
Function XmlOptionItemsHelperFactory__sget_CLASSNAME%()
    XmlOptionItemsHelperFactory__clinit()
    Return XmlOptionItemsHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function XmlOptionItemsHelperFactory__sset_CLASSNAME%(v%)
    XmlOptionItemsHelperFactory__clinit()
    XmlOptionItemsHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global XmlOptionItemsHelperFactory__sv_FACTORYNAME% = 0
Function XmlOptionItemsHelperFactory__sget_FACTORYNAME%()
    XmlOptionItemsHelperFactory__clinit()
    Return XmlOptionItemsHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function XmlOptionItemsHelperFactory__sset_FACTORYNAME%(v%)
    XmlOptionItemsHelperFactory__clinit()
    XmlOptionItemsHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function XmlOptionItemsHelperFactory__clinit%()
    If (XmlOptionItemsHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    XmlOptionItemsHelperFactory__sinit = 1
    Object__clinit()
    XmlOptionItemsHelperFactory__sv_CLASSNAME = jr_str(jls_9cff875f81d535de)
    XmlOptionItemsHelperFactory__sv_FACTORYNAME = jr_str(jls_3259451b37fb1daa)
    Return 0
    Return 0
End Function
Function XmlOptionItemsHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function XmlOptionItemsHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlOptionItemsHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function XmlOptionItemsHelperFactory__new_0%()
    Local this%
    XmlOptionItemsHelperFactory__clinit()
    this = jnew(jcid_XmlOptionItemsHelperFactory, jsize_XmlOptionItemsHelperFactory)
    XmlOptionItemsHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function XmlOptionItemsHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(XmlOptionItemsHelperFactory__uget_FACTORYNAME(this), XmlOptionItemsHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_3259451b37fb1daa "XmlOptionHelperFactory"
; jstr jls_9cff875f81d535de "admin.taghelpers.XmlOptionItemsHelper"

