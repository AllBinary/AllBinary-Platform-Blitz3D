; jpackage org.allbinary.image
; jclass IndexedAnimationToImageArrayUtil extends Object
Global IndexedAnimationToImageArrayUtil__sinit% = 0
Function IndexedAnimationToImageArrayUtil__clinit%()
    If (IndexedAnimationToImageArrayUtil__sinit <> 0) Then
        Return 0
    EndIf
    IndexedAnimationToImageArrayUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function IndexedAnimationToImageArrayUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function IndexedAnimationToImageArrayUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return IndexedAnimationToImageArrayUtil__initFields(this)
    Return 0
End Function
Function IndexedAnimationToImageArrayUtil__new_0%()
    Local this%
    IndexedAnimationToImageArrayUtil__clinit()
    this = jnew(jcid_IndexedAnimationToImageArrayUtil, jsize_IndexedAnimationToImageArrayUtil)
    IndexedAnimationToImageArrayUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function IndexedAnimationToImageArrayUtil__s_getInstance_3__pIIO%(p_width%, p_height%, p_sequentialAnimationInterface%)
    Local l_width%, l_height%, l_sequentialAnimationInterface%, l_size%, l_imageArray%, l_index%
    Local jfirst_N71261%
    IndexedAnimationToImageArrayUtil__clinit()
    l_width = p_width
    l_height = p_height
    l_sequentialAnimationInterface = p_sequentialAnimationInterface
    l_size = jm_getAnimationSize_0(l_sequentialAnimationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageArray = jr_newArray(l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N71261 = 1
    Repeat
        If (Not jfirst_N71261) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71261 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_setFrame_1__hI(l_sequentialAnimationInterface, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_imageArray, l_index, jm_getInstanceWH_3__hIIO__xint_int_IndexedAnimation(AnimationFrameToImageUtil__s_getInstance_0(), l_width, l_height, l_sequentialAnimationInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_imageArray
    Return 0
    Return 0
End Function

