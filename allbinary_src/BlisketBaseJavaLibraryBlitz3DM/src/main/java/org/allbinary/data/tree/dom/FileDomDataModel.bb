; jpackage org.allbinary.data.tree.dom
; jclass FileDomDataModel extends Object implements DomNodeInterface
; jfield FileDomDataModel file
Global FileDomDataModel__sinit% = 0
Function FileDomDataModel__clinit%()
    If (FileDomDataModel__sinit <> 0) Then
        Return 0
    EndIf
    FileDomDataModel__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function FileDomDataModel__initFields%(this%)
    Return 0
    Return 0
End Function
Function FileDomDataModel__init_1%(this%, p_file%)
    Local l_file%
    l_file = p_file
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileDomDataModel__initFields(this)
    FileDomDataModel__uset_file(this, l_file)
    Return 0
    Return 0
End Function
Function FileDomDataModel__new_1%(p_file%)
    Local this%
    FileDomDataModel__clinit()
    this = jnew(jcid_FileDomDataModel, jsize_FileDomDataModel)
    FileDomDataModel__init_1(this, p_file)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FileDomDataModel__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_tableMappingInterface%, l_hashMap%
    l_document = p_document
    l_tableMappingInterface = FileTableMapping__new_1(FileDomDataModel__uget_file(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = jm_toHashMap_0(l_tableMappingInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ModDomHelper__s_createNodeWithValueNodes_3__hOSO(l_document, jr_str(jls_8c7dd922ad47494f), l_hashMap)
    Return 0
    Return 0
End Function
; jstr jls_8c7dd922ad47494f "file"

