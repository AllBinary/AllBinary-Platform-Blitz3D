; jpackage admin.taghelpers
; jclass UserHelperFactory extends Object implements TagHelperFactoryInterface
Global UserHelperFactory__sinit% = 0
Global UserHelperFactory__sv_CLASSNAME% = 0
Function UserHelperFactory__sget_CLASSNAME%()
    UserHelperFactory__clinit()
    Return UserHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function UserHelperFactory__sset_CLASSNAME%(v%)
    UserHelperFactory__clinit()
    UserHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global UserHelperFactory__sv_FACTORYNAME% = 0
Function UserHelperFactory__sget_FACTORYNAME%()
    UserHelperFactory__clinit()
    Return UserHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function UserHelperFactory__sset_FACTORYNAME%(v%)
    UserHelperFactory__clinit()
    UserHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function UserHelperFactory__clinit%()
    If (UserHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    UserHelperFactory__sinit = 1
    Object__clinit()
    UserHelperFactory__sv_CLASSNAME = jr_str(jls_3ad6151768974acd)
    UserHelperFactory__sv_FACTORYNAME = jr_str(jls_976551027fe84f37)
    Return 0
    Return 0
End Function
Function UserHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function UserHelperFactory__new_0%()
    Local this%
    UserHelperFactory__clinit()
    this = jnew(jcid_UserHelperFactory, jsize_UserHelperFactory)
    UserHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(UserHelperFactory__uget_FACTORYNAME(this), UserHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_3ad6151768974acd "admin.taghelpers.UserHelper"
; jstr jls_976551027fe84f37 "UserHelperFactory"

