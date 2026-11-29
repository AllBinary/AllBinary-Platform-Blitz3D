; jpackage org.allbinary.media.image.search
; jclass ImageComparisonSearchResultsEvent extends AllBinaryEventObject
; jfield ImageComparisonSearchResultsEvent imageComparisonSearch
Global ImageComparisonSearchResultsEvent__sinit% = 0
Function ImageComparisonSearchResultsEvent__clinit%()
    If (ImageComparisonSearchResultsEvent__sinit <> 0) Then
        Return 0
    EndIf
    ImageComparisonSearchResultsEvent__sinit = 1
    AllBinaryEventObject__clinit()
    Return 0
    Return 0
End Function
Function ImageComparisonSearchResultsEvent__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageComparisonSearchResultsEvent__init_2%(this%, p_anyType%, p_imageComparisonSearch%)
    Local l_anyType%, l_imageComparisonSearch%
    l_anyType = p_anyType
    l_imageComparisonSearch = p_imageComparisonSearch
    AllBinaryEventObject__init_1(this, l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageComparisonSearchResultsEvent__initFields(this)
    jm_setImageComparisonSearch_1__hO(this, l_imageComparisonSearch)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageComparisonSearchResultsEvent__new_2%(p_anyType%, p_imageComparisonSearch%)
    Local this%
    ImageComparisonSearchResultsEvent__clinit()
    this = jnew(jcid_ImageComparisonSearchResultsEvent, jsize_ImageComparisonSearchResultsEvent)
    ImageComparisonSearchResultsEvent__init_2(this, p_anyType, p_imageComparisonSearch)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageComparisonSearchResultsEvent__m_getImageComparisonSearch_0%(this%)
    Return ImageComparisonSearchResultsEvent__uget_imageComparisonSearch(this)
    Return 0
    Return 0
End Function
Function ImageComparisonSearchResultsEvent__m_setImageComparisonSearch_1__pO%(this%, p_imageComparisonSearch%)
    Local l_imageComparisonSearch%
    l_imageComparisonSearch = p_imageComparisonSearch
    ImageComparisonSearchResultsEvent__uset_imageComparisonSearch(this, l_imageComparisonSearch)
    Return 0
    Return 0
End Function

