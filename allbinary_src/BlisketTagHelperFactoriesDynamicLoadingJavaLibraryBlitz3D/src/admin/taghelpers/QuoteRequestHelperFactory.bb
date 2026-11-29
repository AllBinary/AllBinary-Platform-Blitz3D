; jpackage admin.taghelpers
; jclass QuoteRequestHelperFactory extends Object implements TagHelperFactoryInterface
Global QuoteRequestHelperFactory__sinit% = 0
Global QuoteRequestHelperFactory__sv_CLASSNAME% = 0
Function QuoteRequestHelperFactory__sget_CLASSNAME%()
    QuoteRequestHelperFactory__clinit()
    Return QuoteRequestHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function QuoteRequestHelperFactory__sset_CLASSNAME%(v%)
    QuoteRequestHelperFactory__clinit()
    QuoteRequestHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global QuoteRequestHelperFactory__sv_FACTORYNAME% = 0
Function QuoteRequestHelperFactory__sget_FACTORYNAME%()
    QuoteRequestHelperFactory__clinit()
    Return QuoteRequestHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function QuoteRequestHelperFactory__sset_FACTORYNAME%(v%)
    QuoteRequestHelperFactory__clinit()
    QuoteRequestHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function QuoteRequestHelperFactory__clinit%()
    If (QuoteRequestHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    QuoteRequestHelperFactory__sinit = 1
    Object__clinit()
    QuoteRequestHelperFactory__sv_CLASSNAME = jr_str(jls_a34bfe770808b644)
    QuoteRequestHelperFactory__sv_FACTORYNAME = jr_str(jls_2083e14da5f44dd4)
    Return 0
    Return 0
End Function
Function QuoteRequestHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function QuoteRequestHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    QuoteRequestHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function QuoteRequestHelperFactory__new_0%()
    Local this%
    QuoteRequestHelperFactory__clinit()
    this = jnew(jcid_QuoteRequestHelperFactory, jsize_QuoteRequestHelperFactory)
    QuoteRequestHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function QuoteRequestHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(QuoteRequestHelperFactory__uget_FACTORYNAME(this), QuoteRequestHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_2083e14da5f44dd4 "QuodeRequestHelperFactory"
; jstr jls_a34bfe770808b644 "admin.taghelpers.QuoteRequestHelper"

