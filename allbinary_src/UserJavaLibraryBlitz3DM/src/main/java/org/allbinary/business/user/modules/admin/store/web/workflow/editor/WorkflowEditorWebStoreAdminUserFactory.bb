; jpackage org.allbinary.business.user.modules.admin.store.web.workflow.editor
; jclass WorkflowEditorWebStoreAdminUserFactory extends Object implements UserFactoryInterface
Global WorkflowEditorWebStoreAdminUserFactory__sinit% = 0
Function WorkflowEditorWebStoreAdminUserFactory__clinit%()
    If (WorkflowEditorWebStoreAdminUserFactory__sinit <> 0) Then
        Return 0
    EndIf
    WorkflowEditorWebStoreAdminUserFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function WorkflowEditorWebStoreAdminUserFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function WorkflowEditorWebStoreAdminUserFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkflowEditorWebStoreAdminUserFactory__initFields(this)
    Return 0
    Return 0
End Function
Function WorkflowEditorWebStoreAdminUserFactory__new_0%()
    Local this%
    WorkflowEditorWebStoreAdminUserFactory__clinit()
    this = jnew(jcid_WorkflowEditorWebStoreAdminUserFactory, jsize_WorkflowEditorWebStoreAdminUserFactory)
    WorkflowEditorWebStoreAdminUserFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WorkflowEditorWebStoreAdminUserFactory__m_getInstance_0%(this%)
    Return WorkflowEditorWebStoreAdminUser__new_0()
    Return 0
    Return 0
End Function
Function WorkflowEditorWebStoreAdminUserFactory__m_getInstance_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Return WorkflowEditorWebStoreAdminUser__new_1(l_hashMap)
    Return 0
    Return 0
End Function

