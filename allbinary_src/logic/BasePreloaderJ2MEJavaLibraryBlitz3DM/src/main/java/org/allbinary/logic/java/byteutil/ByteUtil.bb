; jpackage org.allbinary.logic.java.byteutil
; jclass ByteUtil extends Object
Global ByteUtil__sinit% = 0
Global ByteUtil__sv_instance% = 0
Function ByteUtil__sget_instance%()
    ByteUtil__clinit()
    Return ByteUtil__sv_instance
    Return 0
End Function
Function ByteUtil__sset_instance%(v%)
    ByteUtil__clinit()
    ByteUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ByteUtil__clinit%()
    If (ByteUtil__sinit <> 0) Then
        Return 0
    EndIf
    ByteUtil__sinit = 1
    Object__clinit()
    ByteUtil__sv_instance = ByteUtil__new_0()
    Return 0
    Return 0
End Function
Function ByteUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function ByteUtil__s_getInstance_0%()
    ByteUtil__clinit()
    Return ByteUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ByteUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ByteUtil__initFields(this)
    Return 0
    Return 0
End Function
Function ByteUtil__new_0%()
    Local this%
    ByteUtil__clinit()
    this = jnew(jcid_ByteUtil, jsize_ByteUtil)
    ByteUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ByteUtil__m_xor_2__pAI%(this%, p_array%, p_mask%)
    Local l_array%, l_mask%, l_bytes%, l_size%, l_index%, l_currentByte%
    l_array = p_array
    l_mask = p_mask
    l_bytes = jr_newArray(jr_alen(l_array))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_array)
    l_index = 0
    l_currentByte = 0
    While (l_index < l_size)
        l_currentByte = jr_aget(l_array, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_bytes, l_index, jr_i8((((l_currentByte Xor l_mask)))))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = (l_index + 1)
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_bytes
    Return 0
    Return 0
End Function
Function ByteUtil__m_not_1__pA%(this%, p_array%)
    Local l_array%, l_bytes%, l_size%, l_index%
    l_array = p_array
    l_bytes = jr_newArray(jr_alen(l_array))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_array)
    l_index = 0
    While (l_index < l_size)
        jr_aset(l_bytes, l_index, jr_i8(((jr_aget(l_array, l_index) Xor -1))))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = (l_index + 1)
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_bytes
    Return 0
    Return 0
End Function
Function ByteUtil__m_xorByte_2__pAI%(this%, p_array%, p_index%)
    Local l_array%, l_index%, l_mask%
    l_array = p_array
    l_index = p_index
    l_mask = 0
    If (l_index = 0) Then
        l_mask = 1
    EndIf
    If (l_index = 1) Then
        l_mask = 2
    EndIf
    If (l_index = 2) Then
        l_mask = 4
    EndIf
    If (l_index = 3) Then
        l_mask = 8
    EndIf
    If (l_index = 4) Then
        l_mask = 16
    EndIf
    If (l_index = 5) Then
        l_mask = 32
    EndIf
    If (l_index = 6) Then
        l_mask = 64
    EndIf
    If (l_index = 7) Then
        l_mask = jr_i8(($FFFFFF81))
    EndIf
    Return jm_xor_2__hAI(this, l_array, l_mask)
    Return 0
    Return 0
End Function
Function ByteUtil__m_compare_2__pAA%(this%, p_newByteArray%, p_oldByteArray%)
    Local l_newByteArray%, l_oldByteArray%, l_size%, l_index%, jfirst_N67088%
    l_newByteArray = p_newByteArray
    l_oldByteArray = p_oldByteArray
    If (jr_alen(l_newByteArray) <> jr_alen(l_oldByteArray)) Then
        Return 0
    Else
    EndIf
    l_size = jr_alen(l_newByteArray)
    l_index = 0
    jfirst_N67088 = 1
    Repeat
        If (Not jfirst_N67088) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67088 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        If (jr_aget(l_newByteArray, l_index) <> jr_aget(l_oldByteArray, l_index)) Then
            Return 0
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function ByteUtil__m_compareWithStats_4__pAIAA%(this%, p_newByteArray%, p_newSize%, p_oldByteArray%, p_stats%)
    Local l_newByteArray%, l_newSize%, l_oldByteArray%, l_stats%, l_size%, l_index%, jfirst_N67576%
    l_newByteArray = p_newByteArray
    l_newSize = p_newSize
    l_oldByteArray = p_oldByteArray
    l_stats = p_stats
    If (l_newSize <> jr_alen(l_oldByteArray)) Then
        jr_aset(l_stats, 0, ($FFFFFFFF))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(l_stats, 2, l_newSize)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(l_stats, 3, jr_alen(l_oldByteArray))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    Else
        jr_aset(l_stats, 0, l_newSize)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jr_aset(l_stats, 1, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = l_newSize
    l_index = 0
    jfirst_N67576 = 1
    Repeat
        If (Not jfirst_N67576) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67576 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        If (jr_aget(l_newByteArray, l_index) <> jr_aget(l_oldByteArray, l_index)) Then
            Return 0
        EndIf
        jr_aset(l_stats, 1, (jr_aget(l_stats, 1) + 1))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function

