import React from 'react';
import 'bootstrap/dist/css/bootstrap.min.css';

const greenStyle = {
    color: 'green',
};

const redStyle = {
    color: 'red',
};


class Todo extends React.Component {
    constructor(props) {
        super(props);
        this.state = { done: null };
    }

    static getDerivedStateFromProps(props, state) {
        if (state.done === null) return { done: props.done };
        return null;
    }

    setDone = () => {
        const nextStatus = !this.state.done;

        this.setState(
            { done: nextStatus },
            () => this.props.update(this.props.id, nextStatus)
        );
    }

    render() {
        const { value } = this.props;
        const { done } = this.state;

        return (
            <React.Fragment>
                <td style={done ? greenStyle : redStyle}>
                    {value}
                </td>
                <td>
                    <button className="btn btn-secondary btn-sm" onClick={this.setDone}>
                        Change status
                    </button>
                </td>
            </React.Fragment>
        );
    }
}

export default Todo;