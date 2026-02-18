// MenuItem.js
import React from "react";

export default function MenuItem({ 
    item, 
    level = 0, 
    openSubmenus = [], // ✅ Now an array
    onToggle, 
    onNavigate 
}) {
    const hasChildren = item.children && item.children.length > 0;
    const isOpen = openSubmenus.includes(item.id); // ✅ Check if in array
    const paddingLeft = level * 16; // 16px per level

    if (hasChildren) {
        // Parent menu item with children
        return (
            <li className="dropdown-submenu">
                <button
                    className="dropdown-item d-flex justify-content-between align-items-center"
                    onClick={(e) => onToggle(e, item.id)}
                    type="button"
                    style={{ paddingLeft: `${paddingLeft + 12}px` }}
                >
                    <span>
                        {item.icon && <i className={`${item.icon} me-2`}></i>}
                        {item.label}
                    </span>
                    <i className={`bi bi-chevron-${isOpen ? 'down' : 'right'}`}></i>
                </button>
                {isOpen && (
                    <ul className="list-unstyled">
                        {item.children.map((child) => (
                            <MenuItem
                                key={child.id}
                                item={child}
                                level={level + 1}
                                openSubmenus={openSubmenus} // ✅ Pass through
                                onToggle={onToggle}
                                onNavigate={onNavigate}
                            />
                        ))}
                    </ul>
                )}
            </li>
        );
    }

    // Leaf node (clickable menu item with path)
    return (
        <li>
            <button
                className="dropdown-item"
                onClick={() => onNavigate(item.path)}
                style={{ paddingLeft: `${paddingLeft + 12}px` }}
            >
                {item.icon && <i className={`${item.icon} me-2`}></i>}
                {item.label}
            </button>
        </li>
    );
}

