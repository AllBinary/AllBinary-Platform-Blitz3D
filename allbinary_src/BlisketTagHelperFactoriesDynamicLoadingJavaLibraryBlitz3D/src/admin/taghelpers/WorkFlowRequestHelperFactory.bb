; jpackage admin.taghelpers
; jclass WorkFlowRequestHelperFactory extends Object implements TagHelperFactoryInterface
Global WorkFlowRequestHelperFactory__sinit% = 0
Global WorkFlowRequestHelperFactory__sv_CLASSNAME% = 0
Function WorkFlowRequestHelperFactory__sget_CLASSNAME%()
    WorkFlowRequestHelperFactory__clinit()
    Return WorkFlowRequestHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function WorkFlowRequestHelperFactory__sset_CLASSNAME%(v%)
    WorkFlowRequestHelperFactory__clinit()
    WorkFlowRequestHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global WorkFlowRequestHelperFactory__sv_FACTORYNAME% = 0
Function WorkFlowRequestHelperFactory__sget_FACTORYNAME%()
    WorkFlowRequestHelperFactory__clinit()
    Return WorkFlowRequestHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function WorkFlowRequestHelperFactory__sset_FACTORYNAME%(v%)
    WorkFlowRequestHelperFactory__clinit()
    WorkFlowRequestHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function WorkFlowRequestHelperFactory__clinit%()
    If (WorkFlowRequestHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    WorkFlowRequestHelperFactory__sinit = 1
    Object__clinit()
    WorkFlowRequestHelperFactory__sv_CLASSNAME = jr_str(jls_d489e7296958615b)
    WorkFlowRequestHelperFactory__sv_FACTORYNAME = jr_str(jls_704f2f4194382132)
    Return 0
    Return 0
End Function
Function WorkFlowRequestHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function WorkFlowRequestHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkFlowRequestHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function WorkFlowRequestHelperFactory__new_0%()
    Local this%
    WorkFlowRequestHelperFactory__clinit()
    this = jnew(jcid_WorkFlowRequestHelperFactory, jsize_WorkFlowRequestHelperFactory)
    WorkFlowRequestHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WorkFlowRequestHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(WorkFlowRequestHelperFactory__uget_FACTORYNAME(this), WorkFlowRequestHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_704f2f4194382132 "WorkFlowHelperFactory"
; jstr jls_d489e7296958615b "admin.taghelpers.WorkFlowHelper"

