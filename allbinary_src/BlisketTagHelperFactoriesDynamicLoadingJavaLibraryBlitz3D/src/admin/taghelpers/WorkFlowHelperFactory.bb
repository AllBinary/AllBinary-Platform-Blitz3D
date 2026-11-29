; jpackage admin.taghelpers
; jclass WorkFlowHelperFactory extends Object implements TagHelperFactoryInterface
Global WorkFlowHelperFactory__sinit% = 0
Global WorkFlowHelperFactory__sv_CLASSNAME% = 0
Function WorkFlowHelperFactory__sget_CLASSNAME%()
    WorkFlowHelperFactory__clinit()
    Return WorkFlowHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function WorkFlowHelperFactory__sset_CLASSNAME%(v%)
    WorkFlowHelperFactory__clinit()
    WorkFlowHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global WorkFlowHelperFactory__sv_FACTORYNAME% = 0
Function WorkFlowHelperFactory__sget_FACTORYNAME%()
    WorkFlowHelperFactory__clinit()
    Return WorkFlowHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function WorkFlowHelperFactory__sset_FACTORYNAME%(v%)
    WorkFlowHelperFactory__clinit()
    WorkFlowHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function WorkFlowHelperFactory__clinit%()
    If (WorkFlowHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    WorkFlowHelperFactory__sinit = 1
    Object__clinit()
    WorkFlowHelperFactory__sv_CLASSNAME = jr_str(jls_d489e7296958615b)
    WorkFlowHelperFactory__sv_FACTORYNAME = jr_str(jls_704f2f4194382132)
    Return 0
    Return 0
End Function
Function WorkFlowHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function WorkFlowHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkFlowHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function WorkFlowHelperFactory__new_0%()
    Local this%
    WorkFlowHelperFactory__clinit()
    this = jnew(jcid_WorkFlowHelperFactory, jsize_WorkFlowHelperFactory)
    WorkFlowHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WorkFlowHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(WorkFlowHelperFactory__uget_FACTORYNAME(this), WorkFlowHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_704f2f4194382132 "WorkFlowHelperFactory"
; jstr jls_d489e7296958615b "admin.taghelpers.WorkFlowHelper"

