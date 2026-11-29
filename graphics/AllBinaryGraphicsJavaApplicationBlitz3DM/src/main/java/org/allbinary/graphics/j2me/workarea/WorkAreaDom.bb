; jpackage org.allbinary.graphics.j2me.workarea
; jclass WorkAreaDom extends Object
; jfield WorkAreaDom name canvasNodeList
Global WorkAreaDom__sinit% = 0
Global WorkAreaDom__sv_WORKAREA% = 0
Function WorkAreaDom__sget_WORKAREA%()
    WorkAreaDom__clinit()
    Return WorkAreaDom__sv_WORKAREA
    Return 0
End Function
Function WorkAreaDom__sset_WORKAREA%(v%)
    WorkAreaDom__clinit()
    WorkAreaDom__sv_WORKAREA = v
    Return v
    Return 0
End Function
Global WorkAreaDom__sv_NAME% = 0
Function WorkAreaDom__sget_NAME%()
    WorkAreaDom__clinit()
    Return WorkAreaDom__sv_NAME
    Return 0
End Function
Function WorkAreaDom__sset_NAME%(v%)
    WorkAreaDom__clinit()
    WorkAreaDom__sv_NAME = v
    Return v
    Return 0
End Function
Global WorkAreaDom__sv_FRAMES% = 0
Function WorkAreaDom__sget_FRAMES%()
    WorkAreaDom__clinit()
    Return WorkAreaDom__sv_FRAMES
    Return 0
End Function
Function WorkAreaDom__sset_FRAMES%(v%)
    WorkAreaDom__clinit()
    WorkAreaDom__sv_FRAMES = v
    Return v
    Return 0
End Function
Function WorkAreaDom__clinit%()
    If (WorkAreaDom__sinit <> 0) Then
        Return 0
    EndIf
    WorkAreaDom__sinit = 1
    Object__clinit()
    WorkAreaDom__sv_WORKAREA = jr_str(jls_cc87076f96b53d2c)
    WorkAreaDom__sv_NAME = jr_str(jls_b068931cc450442b)
    WorkAreaDom__sv_FRAMES = jr_str(jls_dcdc1ac079a91d51)
    Return 0
    Return 0
End Function
Function WorkAreaDom__initFields%(this%)
    Return 0
    Return 0
End Function
Function WorkAreaDom__init_1%(this%, p_document%)
    Local l_document%, l_workAreaNodeList%, l_numberOfworkAreas%, l_numberOfNodes%, l_nameNode%
    Local l_nameTextNode%
    l_document = p_document
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaDom__initFields(this)
    l_workAreaNodeList = jm_getElementsByTagName_1__hS(l_document, WorkAreaDom__uget_WORKAREA(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_workAreaNodeList <> 0) Then
        l_numberOfworkAreas = jm_getLength_0(l_workAreaNodeList)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_numberOfworkAreas = 1) Then
            l_numberOfNodes = jm_getLength_0(l_workAreaNodeList)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_nameNode = jm_searchNodeList_2__hSU(DomHelper__s_getInstance_0(), WorkAreaDom__uget_NAME(this), jm_getChildNodes_0(jm_item_1__hI(l_workAreaNodeList, 0)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_nameTextNode = jm_getFirstChild_0(l_nameNode)
            If (jexc <> 0) Then
                Return 0
            EndIf
            WorkAreaDom__uset_name(this, jm_getNodeValue_0(l_nameTextNode))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jthrow(Exception__new_1(jr_concat(jr_str(jls_328a121b73948561), jr_strOfLong(l_numberOfworkAreas))))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        WorkAreaDom__uset_canvasNodeList(this, jm_getChildrenWithoutTextNodes_2__hSU(DomHelper__s_getInstance_0(), WorkAreaDom__sget_FRAMES(), jm_getChildNodes_0(jm_item_1__hI(l_workAreaNodeList, 0))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_str(jls_1ff7adce5ea4ab69)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaDom__new_1%(p_document%)
    Local this%
    WorkAreaDom__clinit()
    this = jnew(jcid_WorkAreaDom, jsize_WorkAreaDom)
    WorkAreaDom__init_1(this, p_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WorkAreaDom__m_getName_0%(this%)
    Return WorkAreaDom__uget_name(this)
    Return 0
    Return 0
End Function
Function WorkAreaDom__m_getCanvasNodes_0%(this%)
    Return WorkAreaDom__uget_canvasNodeList(this)
    Return 0
    Return 0
End Function
; jstr jls_1ff7adce5ea4ab69 "workArea Node Not Found"
; jstr jls_328a121b73948561 "Wrong Number of WorkAreas: "
; jstr jls_b068931cc450442b "name"
; jstr jls_cc87076f96b53d2c "workArea"
; jstr jls_dcdc1ac079a91d51 "frames"

