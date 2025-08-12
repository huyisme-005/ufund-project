import { Component, OnInit } from '@angular/core';
import { Message } from '../Message';
import { MessageService } from '../message.service';

@Component({
  selector: 'app-messages',
  standalone: false,
  templateUrl: './messages.component.html',
  styleUrl: './messages.component.css'
})
export class MessagesComponent implements OnInit {
  messages: Message[] = [];
  filteredMessages: Message[] = [];
  isManager: boolean = false;
  userName: String | null = '';
  private apiUrl = 'http://localhost:8080/messages';  
  http: any;
  searchTerm: string = '';
  error: string = '';
  messageContent: string = '';
  sendToUser: string = '';

  constructor(private messageService: MessageService) {}

  ngOnInit(): void {
    this.userName = localStorage.getItem('username');
    this.isManager = this.getCurrentUserRole();
    this.getMessages();
  }

  getCurrentUserRole(): boolean {
    if(this.userName == 'admin'){
      return true;
    } else {
      return false;
    }
  }

   /**
  * Get's all the messages.
  */
   getMessages(): void {
    this.messageService.getMessages()
        .subscribe(messages => {this.messages = messages;
            this.filteredMessages = messages.reverse(); // Initialize filteredMessages with all messages

        });
  }

  /**
   * @brief function to search for helper based on username
   * @param term the name to search for.
   * @returns the list of messages based on username
   */
   searchHelper(term: string): void {
    if(this.searchTerm) {
      this.searchTerm = term.trim().toLowerCase();
      //this.getMessages();
      if (!this.searchTerm) {
        // If the term is empty, reset the filteredMessages to all messages
        this.filteredMessages = [...this.messages];
        return;
      }
      
      // Filter messages by term (case insensitive)
      this.filteredMessages = this.messages.filter(message =>
        message.user.toLowerCase().includes(this.searchTerm)
      );
    } else {
      this.filteredMessages = [...this.messages];
    }
  }

  create(message: string): void {
    if(message == ''){
      return;
    }
    console.log('Sending Message');
    const currentUser: string = this.userName?.toString() ?? '';
    let newMessage: Message = {
      id: 1,
      user: currentUser,
      content: message,
      toUser: false
    }
    console.log(newMessage);
    this.messageService.createMessage(newMessage).subscribe(
      (response) => {
        console.log('Message sent successfully:', response);
        this.messages.unshift(newMessage);
      },
      (error) => {
        console.error('Error sending message:', error);
      }
    );
  }

  createMessageManager(message: string, toUsername: string): void {
    if(message == '' || toUsername == ''){
      return;
    }
    let newMessage: Message = {
      id: 1,
      user: toUsername,
      content: message,
      toUser: true
    }
    

    this.messageService.createMessage(newMessage).subscribe(
      (response) => {
        console.log('Message sent successfully:', response);
        this.messages.unshift(newMessage);
        this.searchHelper(this.searchTerm);
        this.error = "";
      },
      (error) => {
        console.error('Error sending message:', error);
        this.error = "Error sending message";
      }
    );
  }
}
