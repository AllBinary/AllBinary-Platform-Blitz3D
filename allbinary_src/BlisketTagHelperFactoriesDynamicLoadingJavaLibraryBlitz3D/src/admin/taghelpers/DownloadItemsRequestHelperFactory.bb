; jpackage admin.taghelpers
; jclass DownloadItemsRequestHelperFactory extends Object implements TagHelperFactoryInterface
Global DownloadItemsRequestHelperFactory__sinit% = 0
Global DownloadItemsRequestHelperFactory__sv_CLASSNAME% = 0
Function DownloadItemsRequestHelperFactory__sget_CLASSNAME%()
    DownloadItemsRequestHelperFactory__clinit()
    Return DownloadItemsRequestHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function DownloadItemsRequestHelperFactory__sset_CLASSNAME%(v%)
    DownloadItemsRequestHelperFactory__clinit()
    DownloadItemsRequestHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global DownloadItemsRequestHelperFactory__sv_FACTORYNAME% = 0
Function DownloadItemsRequestHelperFactory__sget_FACTORYNAME%()
    DownloadItemsRequestHelperFactory__clinit()
    Return DownloadItemsRequestHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function DownloadItemsRequestHelperFactory__sset_FACTORYNAME%(v%)
    DownloadItemsRequestHelperFactory__clinit()
    DownloadItemsRequestHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function DownloadItemsRequestHelperFactory__clinit%()
    If (DownloadItemsRequestHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    DownloadItemsRequestHelperFactory__sinit = 1
    Object__clinit()
    DownloadItemsRequestHelperFactory__sv_CLASSNAME = jr_str(jls_9fe1d43e9cc985d6)
    DownloadItemsRequestHelperFactory__sv_FACTORYNAME = jr_str(jls_d3d3f969746edf40)
    Return 0
    Return 0
End Function
Function DownloadItemsRequestHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function DownloadItemsRequestHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadItemsRequestHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function DownloadItemsRequestHelperFactory__new_0%()
    Local this%
    DownloadItemsRequestHelperFactory__clinit()
    this = jnew(jcid_DownloadItemsRequestHelperFactory, jsize_DownloadItemsRequestHelperFactory)
    DownloadItemsRequestHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DownloadItemsRequestHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(DownloadItemsRequestHelperFactory__uget_FACTORYNAME(this), DownloadItemsRequestHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_9fe1d43e9cc985d6 "admin.taghelpers.DownloadItemsRequestHelper"
; jstr jls_d3d3f969746edf40 "DownloadItemsRequestHelperFactory"

