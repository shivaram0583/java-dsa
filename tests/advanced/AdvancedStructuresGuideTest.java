package advanced;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdvancedStructuresGuideTest {

    @Test
    void minAndMaxStacksTrackExtremes() {
        AdvancedStructuresGuide.MinStack minStack = new AdvancedStructuresGuide.MinStack();
        minStack.push(5);
        minStack.push(2);
        minStack.push(7);
        assertEquals(2, minStack.getMin());
        minStack.pop();
        assertEquals(2, minStack.getMin());

        AdvancedStructuresGuide.MaxStack maxStack = new AdvancedStructuresGuide.MaxStack();
        maxStack.push(5);
        maxStack.push(9);
        maxStack.push(1);
        assertEquals(9, maxStack.peekMax());
        maxStack.pop();
        assertEquals(9, maxStack.peekMax());
    }

    @Test
    void stackUsingQueueBehavesLikeStack() {
        AdvancedStructuresGuide.StackUsingQueue stack = new AdvancedStructuresGuide.StackUsingQueue();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        assertEquals(30, stack.top());
        assertEquals(30, stack.pop());
        assertEquals(20, stack.top());
    }
}