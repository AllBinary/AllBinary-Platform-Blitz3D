; jpackage org.allbinary.logic.java.array
; jclass IntArrayUtil extends Object
Global IntArrayUtil__sinit% = 0
Function IntArrayUtil__clinit%()
    If (IntArrayUtil__sinit <> 0) Then
        Return 0
    EndIf
    IntArrayUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function IntArrayUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function IntArrayUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    IntArrayUtil__initFields(this)
    Return 0
    Return 0
End Function
Function IntArrayUtil__new_0%()
    Local this%
    IntArrayUtil__clinit()
    this = jnew(jcid_IntArrayUtil, jsize_IntArrayUtil)
    IntArrayUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function IntArrayUtil__s_toString_1__pA%(p_array%)
    Local l_array%, l_stringBuffer%, l_index%, jfirst_N66099%
    IntArrayUtil__clinit()
    l_array = p_array
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N66099 = 1
    Repeat
        If (Not jfirst_N66099) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N66099 = 0
        If (Not (l_index < jr_alen(l_array))) Then
            Exit
        EndIf
        jm_appendint_1__hI(l_stringBuffer, jr_aget(l_array, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_index < jr_alen(l_array)) Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_fc763cb31e9938f3))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function IntArrayUtil__s_toString_1__pA%(p_array%)
    Local l_array%, l_stringBuffer%, l_index%, jfirst_N66405%, l_index2%, jfirst_N66440%
    IntArrayUtil__clinit()
    l_array = p_array
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N66405 = 1
    Repeat
        If (Not jfirst_N66405) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N66405 = 0
        If (Not (l_index < jr_alen(l_array))) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_f95b70fdc3088560))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index2 = 0
        jfirst_N66440 = 1
        Repeat
            If (Not jfirst_N66440) Then
                l_index2 = (l_index2 + 1)
            EndIf
            jfirst_N66440 = 0
            If (Not (l_index2 < jr_alen(jr_aget(l_array, l_index)))) Then
                Exit
            EndIf
            jm_appendint_1__hU(l_stringBuffer, jr_aget(jr_aget(l_array, l_index), l_index2))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_index2 < (jr_alen(jr_aget(l_array, l_index)) - 1)) Then
                jm_append_1__hS(l_stringBuffer, jr_str(jls_fc763cb31e9938f3))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_cbb184dd8e05c970))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_index < (jr_alen(l_array) - 1)) Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_0135d59130b9856e))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function IntArrayUtil__s_toString_1__pA%(p_array%)
    Local l_array%, l_stringBuffer%, l_index%, jfirst_N66973%, l_index2%, jfirst_N67008%, l_index3%
    Local jfirst_N67043%
    IntArrayUtil__clinit()
    l_array = p_array
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N66973 = 1
    Repeat
        If (Not jfirst_N66973) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N66973 = 0
        If (Not (l_index < jr_alen(l_array))) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_f95b70fdc3088560))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index2 = 0
        jfirst_N67008 = 1
        Repeat
            If (Not jfirst_N67008) Then
                l_index2 = (l_index2 + 1)
            EndIf
            jfirst_N67008 = 0
            If (Not (l_index2 < jr_alen(jr_aget(l_array, l_index)))) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_f95b70fdc3088560))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index3 = 0
            jfirst_N67043 = 1
            Repeat
                If (Not jfirst_N67043) Then
                    l_index3 = (l_index3 + 1)
                EndIf
                jfirst_N67043 = 0
                If (Not (l_index3 < jr_alen(jr_aget(jr_aget(l_array, l_index), l_index2)))) Then
                    Exit
                EndIf
                jm_appendint_1__hU(l_stringBuffer, jr_aget(jr_aget(jr_aget(l_array, l_index), l_index2), l_index3))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (l_index3 < (jr_alen(jr_aget(jr_aget(l_array, l_index), l_index2)) - 1)) Then
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_fc763cb31e9938f3))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_cbb184dd8e05c970))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_index2 < (jr_alen(jr_aget(l_array, l_index)) - 1)) Then
                jm_append_1__hS(l_stringBuffer, jr_str(jls_fc763cb31e9938f3))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_cbb184dd8e05c970))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_index < (jr_alen(l_array) - 1)) Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_0135d59130b9856e))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_0135d59130b9856e ", ~000A"
; jstr jls_cbb184dd8e05c970 "}"
; jstr jls_f95b70fdc3088560 "{"
; jstr jls_fc763cb31e9938f3 ", "

