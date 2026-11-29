; jpackage org.allbinary.logic.visual.transform.info
; jclass TransformInfoProperties extends Object
; jfield TransformInfoProperties name label description objectFileName objectConfigFileName templateFileName
Global TransformInfoProperties__sinit% = 0
Function TransformInfoProperties__clinit%()
    If (TransformInfoProperties__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoProperties__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TransformInfoProperties__initFields%(this%)
    Return 0
    Return 0
End Function
Function TransformInfoProperties__init_6%(this%, p_name%, p_label%, p_description%, p_objectFileName%, p_objectConfigFileName%, p_templateFileName%)
    Local l_name%, l_label%, l_description%, l_objectFileName%, l_objectConfigFileName%, l_templateFileName%
    l_name = p_name
    l_label = p_label
    l_description = p_description
    l_objectFileName = p_objectFileName
    l_objectConfigFileName = p_objectConfigFileName
    l_templateFileName = p_templateFileName
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoProperties__initFields(this)
    TransformInfoProperties__uset_name(this, l_name)
    TransformInfoProperties__uset_label(this, l_label)
    TransformInfoProperties__uset_description(this, l_description)
    TransformInfoProperties__uset_objectFileName(this, l_objectFileName)
    TransformInfoProperties__uset_templateFileName(this, l_templateFileName)
    TransformInfoProperties__uset_objectConfigFileName(this, l_objectConfigFileName)
    Return 0
    Return 0
End Function
Function TransformInfoProperties__new_6%(p_name%, p_label%, p_description%, p_objectFileName%, p_objectConfigFileName%, p_templateFileName%)
    Local this%
    TransformInfoProperties__clinit()
    this = jnew(jcid_TransformInfoProperties, jsize_TransformInfoProperties)
    TransformInfoProperties__init_6(this, p_name, p_label, p_description, p_objectFileName, p_objectConfigFileName, p_templateFileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoProperties__m_setName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfoProperties__uset_name(this, l_value)
    Return 0
    Return 0
End Function
Function TransformInfoProperties__m_setDescription_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfoProperties__uset_description(this, l_value)
    Return 0
    Return 0
End Function
Function TransformInfoProperties__m_setViewFile_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfoProperties__uset_objectFileName(this, l_value)
    Return 0
    Return 0
End Function
Function TransformInfoProperties__m_setTemplateFile_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfoProperties__uset_templateFileName(this, l_value)
    Return 0
    Return 0
End Function
Function TransformInfoProperties__m_setObjectConfigFile_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfoProperties__uset_objectConfigFileName(this, l_value)
    Return 0
    Return 0
End Function
Function TransformInfoProperties__m_getName_0%(this%)
    Return TransformInfoProperties__uget_name(this)
    Return 0
    Return 0
End Function
Function TransformInfoProperties__m_getLabel_0%(this%)
    Return TransformInfoProperties__uget_label(this)
    Return 0
    Return 0
End Function
Function TransformInfoProperties__m_getDescription_0%(this%)
    Return TransformInfoProperties__uget_description(this)
    Return 0
    Return 0
End Function
Function TransformInfoProperties__m_getViewFile_0%(this%)
    Return TransformInfoProperties__uget_objectFileName(this)
    Return 0
    Return 0
End Function
Function TransformInfoProperties__m_getTemplateFile_0%(this%)
    Return TransformInfoProperties__uget_templateFileName(this)
    Return 0
    Return 0
End Function
Function TransformInfoProperties__m_getObjectConfigFile_0%(this%)
    Return TransformInfoProperties__uget_objectConfigFileName(this)
    Return 0
    Return 0
End Function

