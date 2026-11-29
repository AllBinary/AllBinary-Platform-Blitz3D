; jpackage org.allbinary.business.category.hierarchy
; jinterface CategoryHierarchyInterface
; jabstract CategoryHierarchyInterface getLevel_0
; jabstract CategoryHierarchyInterface getLevelString_0
; jabstract CategoryHierarchyInterface getRoot_0
; jabstract CategoryHierarchyInterface getParent_0
; jabstract CategoryHierarchyInterface setLevel_1
; jabstract CategoryHierarchyInterface setRoot_1
; jabstract CategoryHierarchyInterface setParent_1
Global CategoryHierarchyInterface__sinit% = 0
Function CategoryHierarchyInterface__clinit%()
    If (CategoryHierarchyInterface__sinit <> 0) Then
        Return 0
    EndIf
    CategoryHierarchyInterface__sinit = 1
    Return 0
    Return 0
End Function

