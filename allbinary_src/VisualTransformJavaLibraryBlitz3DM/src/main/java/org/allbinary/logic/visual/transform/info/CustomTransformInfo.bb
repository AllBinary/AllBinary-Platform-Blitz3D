; jpackage org.allbinary.logic.visual.transform.info
; jclass CustomTransformInfo extends TransformInfo implements TransformInfoInterface
Global CustomTransformInfo__sinit% = 0
Function CustomTransformInfo__clinit%()
    If (CustomTransformInfo__sinit <> 0) Then
        Return 0
    EndIf
    CustomTransformInfo__sinit = 1
    TransformInfo__clinit()
    Return 0
    Return 0
End Function
Function CustomTransformInfo__initFields%(this%)
    Return 0
    Return 0
End Function
Function CustomTransformInfo__init_8%(this%, p_outputTypeName%, p_inputOutputTypeName%, p_inputOutputTypeFile%, p_name%, p_objectFileName%, p_objectConfigFileName%, p_templateFileName%, p_dataFileName%)
    Local l_outputTypeName%, l_inputOutputTypeName%, l_inputOutputTypeFile%, l_name%, l_objectFileName%
    Local l_objectConfigFileName%, l_templateFileName%, l_dataFileName%
    l_outputTypeName = p_outputTypeName
    l_inputOutputTypeName = p_inputOutputTypeName
    l_inputOutputTypeFile = p_inputOutputTypeFile
    l_name = p_name
    l_objectFileName = p_objectFileName
    l_objectConfigFileName = p_objectConfigFileName
    l_templateFileName = p_templateFileName
    l_dataFileName = p_dataFileName
    TransformInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomTransformInfo__initFields(this)
    Return 0
    Return 0
End Function
Function CustomTransformInfo__new_8%(p_outputTypeName%, p_inputOutputTypeName%, p_inputOutputTypeFile%, p_name%, p_objectFileName%, p_objectConfigFileName%, p_templateFileName%, p_dataFileName%)
    Local this%
    CustomTransformInfo__clinit()
    this = jnew(jcid_CustomTransformInfo, jsize_CustomTransformInfo)
    CustomTransformInfo__init_8(this, p_outputTypeName, p_inputOutputTypeName, p_inputOutputTypeFile, p_name, p_objectFileName, p_objectConfigFileName, p_templateFileName, p_dataFileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

