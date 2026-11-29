; jpackage admin.taghelpers
; jclass DownloadItemsHelperFactory extends Object implements TagHelperFactoryInterface
Global DownloadItemsHelperFactory__sinit% = 0
Global DownloadItemsHelperFactory__sv_CLASSNAME% = 0
Function DownloadItemsHelperFactory__sget_CLASSNAME%()
    DownloadItemsHelperFactory__clinit()
    Return DownloadItemsHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function DownloadItemsHelperFactory__sset_CLASSNAME%(v%)
    DownloadItemsHelperFactory__clinit()
    DownloadItemsHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global DownloadItemsHelperFactory__sv_FACTORYNAME% = 0
Function DownloadItemsHelperFactory__sget_FACTORYNAME%()
    DownloadItemsHelperFactory__clinit()
    Return DownloadItemsHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function DownloadItemsHelperFactory__sset_FACTORYNAME%(v%)
    DownloadItemsHelperFactory__clinit()
    DownloadItemsHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function DownloadItemsHelperFactory__clinit%()
    If (DownloadItemsHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    DownloadItemsHelperFactory__sinit = 1
    Object__clinit()
    DownloadItemsHelperFactory__sv_CLASSNAME = jr_str(jls_c465a6791d0b8fd0)
    DownloadItemsHelperFactory__sv_FACTORYNAME = jr_str(jls_48fdc5fc15f92464)
    Return 0
    Return 0
End Function
Function DownloadItemsHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function DownloadItemsHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadItemsHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function DownloadItemsHelperFactory__new_0%()
    Local this%
    DownloadItemsHelperFactory__clinit()
    this = jnew(jcid_DownloadItemsHelperFactory, jsize_DownloadItemsHelperFactory)
    DownloadItemsHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DownloadItemsHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(DownloadItemsHelperFactory__uget_FACTORYNAME(this), DownloadItemsHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_48fdc5fc15f92464 "DownloadItemsHelperFactory"
; jstr jls_c465a6791d0b8fd0 "admin.taghelpers.DownloadItemsHelper"

