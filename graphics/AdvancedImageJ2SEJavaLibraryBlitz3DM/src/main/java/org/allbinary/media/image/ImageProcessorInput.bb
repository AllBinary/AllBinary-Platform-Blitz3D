; jpackage org.allbinary.media.image
; jclass ImageProcessorInput extends Object
; jfield ImageProcessorInput bufferedImageArray files
Global ImageProcessorInput__sinit% = 0
Function ImageProcessorInput__clinit%()
    If (ImageProcessorInput__sinit <> 0) Then
        Return 0
    EndIf
    ImageProcessorInput__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageProcessorInput__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageProcessorInput__init_2%(this%, p_files%, p_bufferedImageArray%)
    Local l_files%, l_bufferedImageArray%
    l_files = p_files
    l_bufferedImageArray = p_bufferedImageArray
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageProcessorInput__initFields(this)
    ImageProcessorInput__uset_bufferedImageArray(this, l_bufferedImageArray)
    ImageProcessorInput__uset_files(this, l_files)
    Return 0
    Return 0
End Function
Function ImageProcessorInput__new_2%(p_files%, p_bufferedImageArray%)
    Local this%
    ImageProcessorInput__clinit()
    this = jnew(jcid_ImageProcessorInput, jsize_ImageProcessorInput)
    ImageProcessorInput__init_2(this, p_files, p_bufferedImageArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageProcessorInput__m_getBufferedImageArray_0%(this%)
    Return ImageProcessorInput__uget_bufferedImageArray(this)
    Return 0
    Return 0
End Function
Function ImageProcessorInput__m_getFiles_0%(this%)
    Return ImageProcessorInput__uget_files(this)
    Return 0
    Return 0
End Function

