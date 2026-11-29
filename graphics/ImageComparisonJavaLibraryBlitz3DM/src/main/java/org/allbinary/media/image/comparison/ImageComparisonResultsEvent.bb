; jpackage org.allbinary.media.image.comparison
; jclass ImageComparisonResultsEvent extends AllBinaryEventObject
; jfield ImageComparisonResultsEvent imageComparisonResult
Global ImageComparisonResultsEvent__sinit% = 0
Function ImageComparisonResultsEvent__clinit%()
    If (ImageComparisonResultsEvent__sinit <> 0) Then
        Return 0
    EndIf
    ImageComparisonResultsEvent__sinit = 1
    AllBinaryEventObject__clinit()
    Return 0
    Return 0
End Function
Function ImageComparisonResultsEvent__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageComparisonResultsEvent__init_2%(this%, p_anyType%, p_imageComparisonInfo%)
    Local l_anyType%, l_imageComparisonInfo%
    l_anyType = p_anyType
    l_imageComparisonInfo = p_imageComparisonInfo
    AllBinaryEventObject__init_1(this, l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageComparisonResultsEvent__initFields(this)
    jm_setImageComparisonResult_1__hO(this, l_imageComparisonInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageComparisonResultsEvent__new_2%(p_anyType%, p_imageComparisonInfo%)
    Local this%
    ImageComparisonResultsEvent__clinit()
    this = jnew(jcid_ImageComparisonResultsEvent, jsize_ImageComparisonResultsEvent)
    ImageComparisonResultsEvent__init_2(this, p_anyType, p_imageComparisonInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageComparisonResultsEvent__m_getImageComparisonResult_0%(this%)
    Return ImageComparisonResultsEvent__uget_imageComparisonResult(this)
    Return 0
    Return 0
End Function
Function ImageComparisonResultsEvent__m_setImageComparisonResult_1__pO%(this%, p_imageComparisonResult%)
    Local l_imageComparisonResult%
    l_imageComparisonResult = p_imageComparisonResult
    ImageComparisonResultsEvent__uset_imageComparisonResult(this, l_imageComparisonResult)
    Return 0
    Return 0
End Function

