; jpackage admin.taghelpers
; jclass XmlOptionItemsRequestHelperFactory extends Object implements TagHelperFactoryInterface
Global XmlOptionItemsRequestHelperFactory__sinit% = 0
Global XmlOptionItemsRequestHelperFactory__sv_CLASSNAME% = 0
Function XmlOptionItemsRequestHelperFactory__sget_CLASSNAME%()
    XmlOptionItemsRequestHelperFactory__clinit()
    Return XmlOptionItemsRequestHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function XmlOptionItemsRequestHelperFactory__sset_CLASSNAME%(v%)
    XmlOptionItemsRequestHelperFactory__clinit()
    XmlOptionItemsRequestHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global XmlOptionItemsRequestHelperFactory__sv_FACTORYNAME% = 0
Function XmlOptionItemsRequestHelperFactory__sget_FACTORYNAME%()
    XmlOptionItemsRequestHelperFactory__clinit()
    Return XmlOptionItemsRequestHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function XmlOptionItemsRequestHelperFactory__sset_FACTORYNAME%(v%)
    XmlOptionItemsRequestHelperFactory__clinit()
    XmlOptionItemsRequestHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function XmlOptionItemsRequestHelperFactory__clinit%()
    If (XmlOptionItemsRequestHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    XmlOptionItemsRequestHelperFactory__sinit = 1
    Object__clinit()
    XmlOptionItemsRequestHelperFactory__sv_CLASSNAME = jr_str(jls_c2018959bd94171c)
    XmlOptionItemsRequestHelperFactory__sv_FACTORYNAME = jr_str(jls_3259451b37fb1daa)
    Return 0
    Return 0
End Function
Function XmlOptionItemsRequestHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function XmlOptionItemsRequestHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlOptionItemsRequestHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function XmlOptionItemsRequestHelperFactory__new_0%()
    Local this%
    XmlOptionItemsRequestHelperFactory__clinit()
    this = jnew(jcid_XmlOptionItemsRequestHelperFactory, jsize_XmlOptionItemsRequestHelperFactory)
    XmlOptionItemsRequestHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function XmlOptionItemsRequestHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(XmlOptionItemsRequestHelperFactory__uget_FACTORYNAME(this), XmlOptionItemsRequestHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_3259451b37fb1daa "XmlOptionHelperFactory"
; jstr jls_c2018959bd94171c "admin.taghelpers.XmlOptionItemsRequestHelper"

