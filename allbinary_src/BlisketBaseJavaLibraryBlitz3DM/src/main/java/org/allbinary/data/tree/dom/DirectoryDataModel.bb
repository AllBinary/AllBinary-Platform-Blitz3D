; jpackage org.allbinary.data.tree.dom
; jclass DirectoryDataModel extends Object implements DomNodeInterface TransformInterface
; jfield DirectoryDataModel fileBasicArrayList transformDocumentInterface NO_TYPE
Global DirectoryDataModel__sinit% = 0
Function DirectoryDataModel__clinit%()
    If (DirectoryDataModel__sinit <> 0) Then
        Return 0
    EndIf
    DirectoryDataModel__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DirectoryDataModel__initFields%(this%)
    DirectoryDataModel__uset_NO_TYPE(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DirectoryDataModel__init_1%(this%, p_file%)
    Local l_file%
    l_file = p_file
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectoryDataModel__initFields(this)
    DirectoryDataModel__uset_fileBasicArrayList(this, jm_search_1__hO(Directory__s_getInstance_0(), l_file))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectoryDataModel__uset_transformDocumentInterface(this, TransformDocumentFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DirectoryDataModel__new_1%(p_file%)
    Local this%
    DirectoryDataModel__clinit()
    this = jnew(jcid_DirectoryDataModel, jsize_DirectoryDataModel)
    DirectoryDataModel__init_1(this, p_file)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DirectoryDataModel__m_getTypeId_0%(this%)
    Return DirectoryDataModel__uget_NO_TYPE(this)
    Return 0
    Return 0
End Function
Function DirectoryDataModel__m_getTransformInfoInterface_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function DirectoryDataModel__m_setTransformDocumentInterface_1__pO%(this%, p_transformDocumentInterface%)
    Local l_transformDocumentInterface%
    l_transformDocumentInterface = p_transformDocumentInterface
    DirectoryDataModel__uset_transformDocumentInterface(this, l_transformDocumentInterface)
    Return 0
    Return 0
End Function
Function DirectoryDataModel__m_getTransformDocumentInterface_0%(this%)
    Return DirectoryDataModel__uget_transformDocumentInterface(this)
    Return 0
    Return 0
End Function
Function DirectoryDataModel__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_dirNode%, l_size%, l_nextFile%, l_fileNode%, l_index%, jfirst_N69687%
    l_document = p_document
    l_dirNode = jm_createElement_1__hS(l_document, jr_str(jls_736007832d2167ba))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(DirectoryDataModel__uget_fileBasicArrayList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nextFile = 0
    l_fileNode = 0
    l_index = 0
    jfirst_N69687 = 1
    Repeat
        If (Not jfirst_N69687) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69687 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_nextFile = jm_get_1__hI(DirectoryDataModel__uget_fileBasicArrayList(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileNode = jm_toXmlNode_1__hO(FileDomDataModel__new_1(l_nextFile), l_document)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hO(l_dirNode, l_fileNode)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_dirNode
    Return 0
    Return 0
End Function
Function DirectoryDataModel__m_toXmlDoc_0%(this%)
    Return jm_getDoc_0(jm_getTransformDocumentInterface_0(this))
    Return 0
    Return 0
End Function
Function DirectoryDataModel__m_view_0%(this%)
    Local l_node%
    l_node = jm_toXmlNode_1__hU(this, jm_getDoc_0(jm_getTransformDocumentInterface_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(jm_getBaseNode_0(jm_getTransformDocumentInterface_0(this)), l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return XmlDocumentHelper__s_toString_1__hU(jm_getDoc_0(jm_getTransformDocumentInterface_0(this)))
    Return 0
    Return 0
End Function
; jstr jls_736007832d2167ba "dir"

